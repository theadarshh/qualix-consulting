'use strict';
// ── AUTH ──────────────────────────────────────────────────────────────
const Auth = {
  token: () => localStorage.getItem('qx_token'),
  user:  () => { try { return JSON.parse(localStorage.getItem('qx_user')||'{}'); } catch { return {}; } },
  check() { if (!this.token()) { window.location.href = '/admin/login.html'; return false; } return true; },
  logout() { localStorage.removeItem('qx_token'); localStorage.removeItem('qx_user'); window.location.href = '/admin/login.html'; }
};

// ── API ────────────────────────────────────────────────────────────────
const Api = {
  async req(method, url, body) {
    const opts = { method, headers: { 'Content-Type': 'application/json', 'Authorization': 'Bearer ' + Auth.token() } };
    if (body) opts.body = JSON.stringify(body);
    const r = await fetch(url, opts);
    if (r.status === 401) { Auth.logout(); return; }
    const d = await r.json();
    if (!r.ok) throw d;
    return d;
  },
  get:    (url)        => Api.req('GET',    url),
  post:   (url, body)  => Api.req('POST',   url, body),
  put:    (url, body)  => Api.req('PUT',    url, body),
  patch:  (url, body)  => Api.req('PATCH',  url, body),
  delete: (url)        => Api.req('DELETE', url),
};

// ── TOAST ──────────────────────────────────────────────────────────────
function toast(msg, type = 'success') {
  const icons = { success: 'fa-circle-check', error: 'fa-circle-xmark', info: 'fa-circle-info' };
  const el = document.createElement('div');
  el.className = `toast ${type}`;
  el.innerHTML = `<i class="fa-solid ${icons[type]} toast-ico"></i><span>${msg}</span>`;
  document.getElementById('toast-container').appendChild(el);
  setTimeout(() => el.remove(), 3500);
}

// ── CONFIRM DIALOG ─────────────────────────────────────────────────────
function confirm(msg, onYes) {
  const overlay = document.getElementById('confirmOverlay');
  document.getElementById('confirmMsg').textContent = msg;
  overlay.classList.add('open');
  document.getElementById('confirmYes').onclick = () => { overlay.classList.remove('open'); onYes(); };
  document.getElementById('confirmNo').onclick  = () => overlay.classList.remove('open');
}

// ── MODAL ──────────────────────────────────────────────────────────────
const Modal = {
  open(id)  { document.getElementById(id).classList.add('open'); },
  close(id) { document.getElementById(id).classList.remove('open'); },
  data: {},
};

// ── UTILS ──────────────────────────────────────────────────────────────
const esc = s => { const d = document.createElement('div'); d.textContent = s||''; return d.innerHTML; };
const fmtDate = s => s ? new Date(s).toLocaleDateString('en-IN', {day:'2-digit',month:'short',year:'numeric'}) : '—';
const fmtPrice = n => n ? '₹' + Number(n).toLocaleString('en-IN') : '—';
const statusBadge = s => {
  const map = { NEW:'badge-new', IN_PROGRESS:'badge-progress', RESPONDED:'badge-responded', CLOSED:'badge-closed' };
  return `<span class="badge ${map[s]||'badge-closed'}">${esc(s||'—')}</span>`;
};
const activeBadge = a => `<span class="badge ${a?'badge-active':'badge-inactive'}">${a?'Active':'Inactive'}</span>`;

// ── SIDEBAR / NAV ──────────────────────────────────────────────────────
function initLayout() {
  if (!Auth.check()) return;
  const user = Auth.user();
  const nameEl = document.getElementById('adminName');
  const emailEl = document.getElementById('adminEmail');
  const initEl = document.getElementById('adminInitial');
  if (nameEl)  nameEl.textContent  = user.name  || 'Admin';
  if (emailEl) emailEl.textContent = user.email || '';
  if (initEl)  initEl.textContent  = (user.name||'A')[0].toUpperCase();
  document.getElementById('logoutBtn')?.addEventListener('click', () => Auth.logout());

  // Mark active nav
  const path = window.location.pathname.split('/').pop().replace('.html','');
  document.querySelectorAll('.nav-item[data-page]').forEach(el => {
    if (el.dataset.page === path) el.classList.add('active');
    el.addEventListener('click', () => { window.location.href = el.dataset.page + '.html'; });
  });
}

// ── DASHBOARD ──────────────────────────────────────────────────────────
async function loadDashboard() {
  try {
    const r = await Api.get('/api/v1/admin/dashboard');
    const d = r.data;
    setText('stat-inquiries',    d.totalInquiries);
    setText('stat-new',          d.newInquiries);
    setText('stat-services',     d.totalServices);
    setText('stat-training',     d.totalTraining);
    setText('stat-testimonials', d.totalTestimonials);
    setText('stat-posts',        d.totalBlogPosts);
  } catch { toast('Failed to load dashboard stats', 'error'); }
}

function setText(id, val) { const el = document.getElementById(id); if (el) el.textContent = val ?? '—'; }

// ── SERVICES ────────────────────────────────────────────────────────────
let _services = [];
async function loadServices() {
  try {
    const r = await Api.get('/api/v1/admin/services');
    _services = r.data || [];
    renderServicesTable(_services);
  } catch { toast('Failed to load services', 'error'); }
}

function renderServicesTable(data) {
  const tbody = document.getElementById('svcTableBody');
  if (!tbody) return;
  if (!data.length) { tbody.innerHTML = `<tr><td colspan="6"><div class="empty-state"><i class="fa-solid fa-inbox"></i><p>No services yet. Click "Add Service" to create one.</p></div></td></tr>`; return; }
  tbody.innerHTML = data.map(s => `
    <tr>
      <td><i class="${esc(s.iconClass||'fa-solid fa-circle')}" style="color:var(--navy-mid);margin-right:8px"></i>${esc(s.title)}</td>
      <td><span class="badge" style="background:#e0e7ff;color:#3730a3">${esc(s.category||'—')}</span></td>
      <td>${esc(s.displayOrder)}</td>
      <td>${activeBadge(s.active)}</td>
      <td>${fmtDate(s.createdAt)}</td>
      <td>
        <div style="display:flex;gap:6px">
          <button class="btn btn-outline btn-sm btn-icon" title="Edit" onclick="openEditService(${s.id})"><i class="fa-solid fa-pen"></i></button>
          <button class="btn btn-danger btn-sm btn-icon" title="Delete" onclick="deleteService(${s.id})"><i class="fa-solid fa-trash"></i></button>
        </div>
      </td>
    </tr>`).join('');
}

function openAddService() { Modal.data.svcId = null; resetForm('svcForm'); document.getElementById('svcModalTitle').textContent = 'Add Service'; Modal.open('svcModal'); }
function openEditService(id) {
  const s = _services.find(x => x.id === id); if (!s) return;
  Modal.data.svcId = id;
  setFormValues('svcForm', s);
  document.getElementById('svcModalTitle').textContent = 'Edit Service';
  Modal.open('svcModal');
}
async function saveSvc() {
  const form = document.getElementById('svcForm');
  const body = getFormValues(form);
  body.active = form.querySelector('[name=active]').checked;
  body.featured = form.querySelector('[name=featured]')?.checked || false;
  body.displayOrder = parseInt(body.displayOrder) || 0;
  try {
    if (Modal.data.svcId) await Api.put('/api/v1/admin/services/' + Modal.data.svcId, body);
    else await Api.post('/api/v1/admin/services', body);
    toast(Modal.data.svcId ? 'Service updated!' : 'Service created!');
    Modal.close('svcModal'); loadServices();
  } catch(e) { toast(e?.message || 'Save failed', 'error'); }
}
async function deleteService(id) {
  confirm('Delete this service? This cannot be undone.', async () => {
    try { await Api.delete('/api/v1/admin/services/' + id); toast('Service deleted'); loadServices(); }
    catch { toast('Delete failed', 'error'); }
  });
}

// ── TRAINING ────────────────────────────────────────────────────────────
let _training = [];
async function loadTraining() {
  try {
    const r = await Api.get('/api/v1/admin/training');
    _training = r.data || [];
    renderTrainingTable(_training);
  } catch { toast('Failed to load training', 'error'); }
}

function renderTrainingTable(data) {
  const tbody = document.getElementById('trnTableBody');
  if (!tbody) return;
  if (!data.length) { tbody.innerHTML = `<tr><td colspan="7"><div class="empty-state"><i class="fa-solid fa-graduation-cap"></i><p>No training programs yet.</p></div></td></tr>`; return; }
  tbody.innerHTML = data.map(t => `
    <tr>
      <td><i class="${esc(t.iconClass||'fa-solid fa-circle')}" style="color:var(--navy-mid);margin-right:8px"></i>${esc(t.title)}</td>
      <td>${esc(t.duration||'—')}</td>
      <td>${fmtPrice(t.price)}</td>
      <td><span class="badge ${t.showPrice!==false?'badge-active':'badge-inactive'}">${t.showPrice!==false?'Visible':'Hidden'}</span></td>
      <td>${activeBadge(t.active)}</td>
      <td>${fmtDate(t.createdAt)}</td>
      <td><div style="display:flex;gap:6px">
        <button class="btn btn-outline btn-sm btn-icon" onclick="openEditTraining(${t.id})"><i class="fa-solid fa-pen"></i></button>
        <button class="btn btn-danger btn-sm btn-icon" onclick="deleteTraining(${t.id})"><i class="fa-solid fa-trash"></i></button>
      </div></td>
    </tr>`).join('');
}

function openAddTraining() { Modal.data.trnId = null; resetForm('trnForm'); document.getElementById('trnModalTitle').textContent = 'Add Training Program'; Modal.open('trnModal'); }
function openEditTraining(id) {
  const t = _training.find(x => x.id === id); if (!t) return;
  Modal.data.trnId = id; setFormValues('trnForm', t);
  document.getElementById('trnModalTitle').textContent = 'Edit Training Program';
  Modal.open('trnModal');
}
async function saveTrn() {
  const form = document.getElementById('trnForm');
  const body = getFormValues(form);
  body.active = form.querySelector('[name=active]').checked;
  body.showPrice = form.querySelector('[name=showPrice]') ? form.querySelector('[name=showPrice]').checked : true;
  body.displayOrder = parseInt(body.displayOrder) || 0;
  body.price = parseFloat(body.price) || null;
  try {
    if (Modal.data.trnId) await Api.put('/api/v1/admin/training/' + Modal.data.trnId, body);
    else await Api.post('/api/v1/admin/training', body);
    toast(Modal.data.trnId ? 'Training updated!' : 'Training created!');
    Modal.close('trnModal'); loadTraining();
  } catch(e) { toast(e?.message || 'Save failed', 'error'); }
}
async function deleteTraining(id) {
  confirm('Delete this training program?', async () => {
    try { await Api.delete('/api/v1/admin/training/' + id); toast('Training deleted'); loadTraining(); }
    catch { toast('Delete failed', 'error'); }
  });
}

// ── TESTIMONIALS ────────────────────────────────────────────────────────
let _testimonials = [];
async function loadTestimonials() {
  try {
    const r = await Api.get('/api/v1/admin/testimonials');
    _testimonials = r.data || [];
    renderTestimonialsTable(_testimonials);
  } catch { toast('Failed to load testimonials', 'error'); }
}

function renderTestimonialsTable(data) {
  const tbody = document.getElementById('testiTableBody');
  if (!tbody) return;
  if (!data.length) { tbody.innerHTML = `<tr><td colspan="5"><div class="empty-state"><i class="fa-solid fa-comment-dots"></i><p>No testimonials yet. Add real client testimonials here.</p></div></td></tr>`; return; }
  tbody.innerHTML = data.map(t => `
    <tr>
      <td><strong>${esc(t.clientName)}</strong><br><span style="font-size:.76rem;color:var(--muted)">${esc(t.designation||'')}${t.company?', '+esc(t.company):''}</span></td>
      <td>${esc(t.industry||'—')}</td>
      <td><span style="color:var(--gold)">${'★'.repeat(Math.min(t.rating||5,5))}</span></td>
      <td>${activeBadge(t.active)}</td>
      <td><div style="display:flex;gap:6px">
        <button class="btn btn-outline btn-sm btn-icon" onclick="openEditTestimonial(${t.id})"><i class="fa-solid fa-pen"></i></button>
        <button class="btn btn-danger btn-sm btn-icon" onclick="deleteTestimonial(${t.id})"><i class="fa-solid fa-trash"></i></button>
      </div></td>
    </tr>`).join('');
}

function openAddTestimonial() { Modal.data.testiId = null; resetForm('testiForm'); document.getElementById('testiModalTitle').textContent = 'Add Testimonial'; Modal.open('testiModal'); }
function openEditTestimonial(id) {
  const t = _testimonials.find(x => x.id === id); if (!t) return;
  Modal.data.testiId = id; setFormValues('testiForm', t);
  document.getElementById('testiModalTitle').textContent = 'Edit Testimonial';
  Modal.open('testiModal');
}
async function saveTesti() {
  const form = document.getElementById('testiForm');
  const body = getFormValues(form);
  body.active = form.querySelector('[name=active]').checked;
  body.rating = parseInt(body.rating) || 5;
  body.displayOrder = parseInt(body.displayOrder) || 0;
  try {
    if (Modal.data.testiId) await Api.put('/api/v1/admin/testimonials/' + Modal.data.testiId, body);
    else await Api.post('/api/v1/admin/testimonials', body);
    toast(Modal.data.testiId ? 'Testimonial updated!' : 'Testimonial added!');
    Modal.close('testiModal'); loadTestimonials();
  } catch(e) { toast(e?.message || 'Save failed', 'error'); }
}
async function deleteTestimonial(id) {
  confirm('Delete this testimonial?', async () => {
    try { await Api.delete('/api/v1/admin/testimonials/' + id); toast('Testimonial deleted'); loadTestimonials(); }
    catch { toast('Delete failed', 'error'); }
  });
}

// ── FAQs ────────────────────────────────────────────────────────────────
let _faqs = [];
async function loadFaqs() {
  try {
    const r = await Api.get('/api/v1/admin/faqs');
    _faqs = r.data || [];
    renderFaqsTable(_faqs);
  } catch { toast('Failed to load FAQs', 'error'); }
}

function renderFaqsTable(data) {
  const tbody = document.getElementById('faqTableBody');
  if (!tbody) return;
  if (!data.length) { tbody.innerHTML = `<tr><td colspan="5"><div class="empty-state"><i class="fa-solid fa-circle-question"></i><p>No FAQs yet.</p></div></td></tr>`; return; }
  tbody.innerHTML = data.map(f => `
    <tr>
      <td style="max-width:320px">${esc(f.question)}</td>
      <td><span class="badge" style="background:#e0e7ff;color:#3730a3">${esc(f.category||'General')}</span></td>
      <td>${esc(f.displayOrder)}</td>
      <td>${activeBadge(f.active)}</td>
      <td><div style="display:flex;gap:6px">
        <button class="btn btn-outline btn-sm btn-icon" onclick="openEditFaq(${f.id})"><i class="fa-solid fa-pen"></i></button>
        <button class="btn btn-danger btn-sm btn-icon" onclick="deleteFaq(${f.id})"><i class="fa-solid fa-trash"></i></button>
      </div></td>
    </tr>`).join('');
}

function openAddFaq() { Modal.data.faqId = null; resetForm('faqForm'); document.getElementById('faqModalTitle').textContent = 'Add FAQ'; Modal.open('faqModal'); }
function openEditFaq(id) {
  const f = _faqs.find(x => x.id === id); if (!f) return;
  Modal.data.faqId = id; setFormValues('faqForm', f);
  document.getElementById('faqModalTitle').textContent = 'Edit FAQ';
  Modal.open('faqModal');
}
async function saveFaq() {
  const form = document.getElementById('faqForm');
  const body = getFormValues(form);
  body.active = form.querySelector('[name=active]').checked;
  body.displayOrder = parseInt(body.displayOrder) || 0;
  try {
    if (Modal.data.faqId) await Api.put('/api/v1/admin/faqs/' + Modal.data.faqId, body);
    else await Api.post('/api/v1/admin/faqs', body);
    toast(Modal.data.faqId ? 'FAQ updated!' : 'FAQ created!');
    Modal.close('faqModal'); loadFaqs();
  } catch(e) { toast(e?.message || 'Save failed', 'error'); }
}
async function deleteFaq(id) {
  confirm('Delete this FAQ?', async () => {
    try { await Api.delete('/api/v1/admin/faqs/' + id); toast('FAQ deleted'); loadFaqs(); }
    catch { toast('Delete failed', 'error'); }
  });
}

// ── INQUIRIES ────────────────────────────────────────────────────────────
let _inqPage = 0, _inqStatus = '', _inqQ = '';
async function loadInquiries(page = 0, status = '', q = '') {
  _inqPage = page; _inqStatus = status; _inqQ = q;
  const params = new URLSearchParams({ page, size: 15 });
  if (status) params.append('status', status);
  if (q) params.append('q', q);
  try {
    const r = await Api.get('/api/v1/admin/inquiries?' + params);
    const d = r.data;
    renderInquiriesTable(d.content);
    renderPagination(d.page, d.totalPages, 'inqPagination', p => loadInquiries(p, _inqStatus, _inqQ));
  } catch { toast('Failed to load inquiries', 'error'); }
}

function renderInquiriesTable(data) {
  const tbody = document.getElementById('inqTableBody');
  if (!tbody) return;
  if (!data.length) { tbody.innerHTML = `<tr><td colspan="7"><div class="empty-state"><i class="fa-solid fa-inbox"></i><p>No inquiries found.</p></div></td></tr>`; return; }
  tbody.innerHTML = data.map(i => `
    <tr>
      <td><strong>${esc(i.fullName)}</strong></td>
      <td><a href="mailto:${esc(i.email)}" style="color:var(--blue)">${esc(i.email)}</a></td>
      <td>${esc(i.phone||'—')}</td>
      <td>${esc(i.companyName||'—')}</td>
      <td><span style="font-size:.76rem">${esc(i.serviceInterest||'General')}</span></td>
      <td>${statusBadge(i.status)}</td>
      <td>${fmtDate(i.createdAt)}</td>
      <td><div style="display:flex;gap:6px">
        <button class="btn btn-outline btn-sm btn-icon" title="View/Update" onclick="openViewInquiry(${i.id})"><i class="fa-solid fa-eye"></i></button>
        <button class="btn btn-danger btn-sm btn-icon" title="Delete" onclick="deleteInquiry(${i.id})"><i class="fa-solid fa-trash"></i></button>
      </div></td>
    </tr>`).join('');
}

let _allInquiries = [];
async function openViewInquiry(id) {
  try {
    const r = await Api.get('/api/v1/admin/inquiries?size=200');
    _allInquiries = r.data.content || [];
    const i = _allInquiries.find(x => x.id === id);
    if (!i) { toast('Inquiry not found', 'error'); return; }
    document.getElementById('inqDetail').innerHTML = `
      <div style="display:grid;grid-template-columns:1fr 1fr;gap:14px;margin-bottom:18px">
        <div><label style="font-size:.72rem;font-weight:700;text-transform:uppercase;color:var(--muted)">Name</label><p style="margin-top:3px">${esc(i.fullName)}</p></div>
        <div><label style="font-size:.72rem;font-weight:700;text-transform:uppercase;color:var(--muted)">Email</label><p style="margin-top:3px"><a href="mailto:${esc(i.email)}" style="color:var(--blue)">${esc(i.email)}</a></p></div>
        <div><label style="font-size:.72rem;font-weight:700;text-transform:uppercase;color:var(--muted)">Phone</label><p style="margin-top:3px">${esc(i.phone||'—')}</p></div>
        <div><label style="font-size:.72rem;font-weight:700;text-transform:uppercase;color:var(--muted)">Company</label><p style="margin-top:3px">${esc(i.companyName||'—')}</p></div>
        <div style="grid-column:1/-1"><label style="font-size:.72rem;font-weight:700;text-transform:uppercase;color:var(--muted)">Service Interest</label><p style="margin-top:3px">${esc(i.serviceInterest||'General Inquiry')}</p></div>
        <div style="grid-column:1/-1"><label style="font-size:.72rem;font-weight:700;text-transform:uppercase;color:var(--muted)">Message</label><p style="margin-top:3px;white-space:pre-wrap;background:var(--bg);padding:12px;border-radius:var(--r)">${esc(i.message)}</p></div>
        <div><label style="font-size:.72rem;font-weight:700;text-transform:uppercase;color:var(--muted)">Received</label><p style="margin-top:3px">${fmtDate(i.createdAt)}</p></div>
        <div><label style="font-size:.72rem;font-weight:700;text-transform:uppercase;color:var(--muted)">IP Address</label><p style="margin-top:3px">${esc(i.ipAddress||'—')}</p></div>
      </div>
      <div class="field"><label>Update Status</label>
        <select id="inqStatus" style="width:100%;padding:10px;border:1.5px solid var(--border);border-radius:var(--r);font-family:inherit">
          ${['NEW','IN_PROGRESS','RESPONDED','CLOSED'].map(s=>`<option value="${s}" ${i.status===s?'selected':''}>${s}</option>`).join('')}
        </select>
      </div>
      <div class="field"><label>Admin Notes</label>
        <textarea id="inqNotes" rows="3" style="width:100%;padding:10px;border:1.5px solid var(--border);border-radius:var(--r);font-family:inherit">${esc(i.adminNotes||'')}</textarea>
      </div>`;
    Modal.data.inqId = id;
    Modal.open('inqModal');
  } catch { toast('Failed to load inquiry', 'error'); }
}

async function saveInquiryStatus() {
  const status = document.getElementById('inqStatus').value;
  const adminNotes = document.getElementById('inqNotes').value;
  try {
    await Api.patch('/api/v1/admin/inquiries/' + Modal.data.inqId + '/status', { status, adminNotes });
    toast('Inquiry updated!'); Modal.close('inqModal'); loadInquiries(_inqPage, _inqStatus, _inqQ);
  } catch { toast('Update failed', 'error'); }
}

async function deleteInquiry(id) {
  confirm('Delete this inquiry permanently?', async () => {
    try { await Api.delete('/api/v1/admin/inquiries/' + id); toast('Inquiry deleted'); loadInquiries(_inqPage, _inqStatus, _inqQ); }
    catch { toast('Delete failed', 'error'); }
  });
}

// ── BLOG ────────────────────────────────────────────────────────────────
let _posts = [];
async function loadPosts() {
  try {
    const r = await Api.get('/api/v1/admin/blog');
    _posts = r.data || [];
    renderPostsTable(_posts);
  } catch { toast('Failed to load posts', 'error'); }
}

function renderPostsTable(data) {
  const tbody = document.getElementById('blogTableBody');
  if (!tbody) return;
  if (!data.length) { tbody.innerHTML = `<tr><td colspan="5"><div class="empty-state"><i class="fa-solid fa-newspaper"></i><p>No blog posts yet.</p></div></td></tr>`; return; }
  tbody.innerHTML = data.map(p => `
    <tr>
      <td><strong>${esc(p.title)}</strong><br><code style="font-size:.72rem;color:var(--muted)">${esc(p.slug)}</code></td>
      <td>${esc(p.category||'—')}</td>
      <td><span class="badge ${p.published?'badge-pub':'badge-draft'}">${p.published?'Published':'Draft'}</span></td>
      <td>${fmtDate(p.createdAt)}</td>
      <td><div style="display:flex;gap:6px">
        <button class="btn btn-outline btn-sm btn-icon" onclick="openEditPost(${p.id})"><i class="fa-solid fa-pen"></i></button>
        <button class="btn btn-danger btn-sm btn-icon" onclick="deletePost(${p.id})"><i class="fa-solid fa-trash"></i></button>
      </div></td>
    </tr>`).join('');
}

function openAddPost() { Modal.data.postId = null; resetForm('postForm'); document.getElementById('postModalTitle').textContent = 'New Blog Post'; Modal.open('postModal'); }
function openEditPost(id) {
  const p = _posts.find(x => x.id === id); if (!p) return;
  Modal.data.postId = id; setFormValues('postForm', p);
  document.getElementById('postForm').querySelector('[name=published]').checked = p.published;
  document.getElementById('postModalTitle').textContent = 'Edit Blog Post';
  Modal.open('postModal');
}
async function savePost() {
  const form = document.getElementById('postForm');
  const body = getFormValues(form);
  body.published = form.querySelector('[name=published]').checked;
  try {
    if (Modal.data.postId) await Api.put('/api/v1/admin/blog/' + Modal.data.postId, body);
    else await Api.post('/api/v1/admin/blog', body);
    toast(Modal.data.postId ? 'Post updated!' : 'Post created!');
    Modal.close('postModal'); loadPosts();
  } catch(e) { toast(e?.message || 'Save failed', 'error'); }
}
async function deletePost(id) {
  confirm('Delete this blog post?', async () => {
    try { await Api.delete('/api/v1/admin/blog/' + id); toast('Post deleted'); loadPosts(); }
    catch { toast('Delete failed', 'error'); }
  });
}

// ── SETTINGS ────────────────────────────────────────────────────────────
async function loadSettings() {
  try {
    const r = await Api.get('/api/v1/admin/settings');
    const data = r.data || [];
    renderSettingsForm(data);
  } catch { toast('Failed to load settings', 'error'); }
}

function renderSettingsForm(data) {
  const container = document.getElementById('settingsContainer');
  if (!container) return;
  const grouped = {};
  data.forEach(s => { if (!grouped[s.category]) grouped[s.category] = []; grouped[s.category].push(s); });
  container.innerHTML = Object.entries(grouped).map(([cat, items]) => `
    <div class="content-card" style="margin-bottom:18px">
      <div class="card-header"><span class="card-title" style="text-transform:capitalize">${cat} Settings</span></div>
      <div class="card-body">
        ${items.map(s => `
          <div class="field">
            <label>${esc(s.description||s.settingKey)}</label>
            <input type="text" id="setting_${esc(s.settingKey)}" value="${esc(s.settingValue||'')}" data-key="${esc(s.settingKey)}" data-cat="${esc(s.category)}">
          </div>`).join('')}
      </div>
    </div>`).join('');
}

async function saveSettings() {
  const inputs = document.querySelectorAll('#settingsContainer input[data-key]');
  const promises = Array.from(inputs).map(inp =>
    Api.put('/api/v1/admin/settings/' + inp.dataset.key, { value: inp.value, category: inp.dataset.cat })
  );
  try { await Promise.all(promises); toast('Settings saved!'); }
  catch { toast('Failed to save some settings', 'error'); }
}

// ── PAGINATION ────────────────────────────────────────────────────────────
function renderPagination(current, total, containerId, callback) {
  const el = document.getElementById(containerId);
  if (!el || total <= 1) { if (el) el.innerHTML = ''; return; }
  const pages = [];
  for (let i = 0; i < total; i++) pages.push(i);
  el.innerHTML = `
    <button class="page-btn" ${current===0?'disabled':''} onclick="(${callback.toString()})(${current-1})"><i class="fa-solid fa-chevron-left"></i></button>
    ${pages.slice(Math.max(0,current-2),Math.min(total,current+3)).map(p =>
      `<button class="page-btn ${p===current?'active':''}" onclick="(${callback.toString()})(${p})">${p+1}</button>`
    ).join('')}
    <button class="page-btn" ${current===total-1?'disabled':''} onclick="(${callback.toString()})(${current+1})"><i class="fa-solid fa-chevron-right"></i></button>`;
}

// ── FORM HELPERS ────────────────────────────────────────────────────────
function getFormValues(form) {
  const data = {};
  new FormData(form).forEach((v, k) => { data[k] = v; });
  form.querySelectorAll('input[type=checkbox]').forEach(cb => { if (!(cb.name in data)) data[cb.name] = false; });
  return data;
}
function setFormValues(formId, data) {
  const form = document.getElementById(formId);
  if (!form) return;
  Object.entries(data).forEach(([k, v]) => {
    const el = form.querySelector('[name="' + k + '"]');
    if (!el) return;
    if (el.type === 'checkbox') el.checked = !!v;
    else el.value = v ?? '';
  });
}
function resetForm(formId) {
  const form = document.getElementById(formId);
  if (form) { form.reset(); form.querySelectorAll('input[type=checkbox]').forEach(cb => cb.checked = false); }
}
