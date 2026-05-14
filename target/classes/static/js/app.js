'use strict';
const CFG={API:'/api/v1/public',WA:'919538731673',WA_MSG:'Hello! I am interested in QUALIX Consulting services. Please guide me.'};
const Api={async get(ep){const r=await fetch(CFG.API+ep);if(!r.ok)throw new Error('HTTP '+r.status);return r.json();},async post(ep,body){const r=await fetch('/api/v1/public'+ep,{method:'POST',headers:{'Content-Type':'application/json'},body:JSON.stringify(body)});const d=await r.json();if(!r.ok)throw{status:r.status,data:d};return d;}};
function initNav(){const nav=document.getElementById('navbar'),ham=document.querySelector('.hamburger'),links=document.querySelector('.nav-links');if(!nav)return;const onScroll=()=>nav.classList.toggle('scrolled',window.scrollY>40);window.addEventListener('scroll',onScroll,{passive:true});onScroll();if(ham&&links){ham.addEventListener('click',()=>{ham.classList.toggle('open');links.classList.toggle('open');document.body.style.overflow=links.classList.contains('open')?'hidden':'';});links.querySelectorAll('.nav-link').forEach(l=>l.addEventListener('click',()=>{ham.classList.remove('open');links.classList.remove('open');document.body.style.overflow='';}))}const p=window.location.pathname;document.querySelectorAll('.nav-link').forEach(l=>{const h=l.getAttribute('href');if(h&&(p.endsWith(h)||(p==='/'&&h==='index.html')))l.classList.add('active');});}
function initAOS(){const obs=new IntersectionObserver(entries=>entries.forEach(e=>{if(e.isIntersecting){e.target.classList.add('visible');obs.unobserve(e.target);}}),{threshold:.08,rootMargin:'0px 0px -34px 0px'});document.querySelectorAll('.aos').forEach(el=>obs.observe(el));}
function initSmooth(){document.querySelectorAll('a[href^="#"]').forEach(a=>a.addEventListener('click',e=>{const t=document.querySelector(a.getAttribute('href'));if(t){e.preventDefault();window.scrollTo({top:t.getBoundingClientRect().top+window.pageYOffset-80,behavior:'smooth'});}}));}
function initWA(){document.querySelectorAll('.wa-btn,.wa-cta,.wa-hero').forEach(el=>el.addEventListener('click',e=>{e.preventDefault();window.open('https://wa.me/'+CFG.WA+'?text='+encodeURIComponent(CFG.WA_MSG),'_blank');}));}
function animateCounters(){document.querySelectorAll('[data-count]').forEach(el=>{const target=parseInt(el.dataset.count),suffix=el.dataset.suffix||'',dur=2000,step=target/(dur/16);let cur=0;const t=setInterval(()=>{cur=Math.min(cur+step,target);el.textContent=Math.floor(cur)+suffix;if(cur>=target)clearInterval(t);},16);});}
function initCounters(){const sec=document.querySelector('.stats-band');if(!sec)return;const obs=new IntersectionObserver(entries=>entries.forEach(e=>{if(e.isIntersecting){animateCounters();obs.disconnect();}}),{threshold:.4});obs.observe(sec);}
const esc=s=>{if(!s)return'';const d=document.createElement('div');d.textContent=s;return d.innerHTML;};
const fmtPrice=n=>n?Number(n).toLocaleString('en-IN'):'0';
const skels=(n,h='28px')=>Array(n).fill(0).map(()=>`<div class="skel-card"><div class="skeleton" style="width:50px;height:50px;border-radius:10px;margin-bottom:16px"></div><div class="skeleton" style="width:70%;height:${h};margin-bottom:9px"></div><div class="skeleton" style="width:100%;height:11px;margin-bottom:7px"></div><div class="skeleton" style="width:88%;height:11px"></div></div>`).join('');
const empty=msg=>`<div style="grid-column:1/-1;text-align:center;padding:52px 20px;color:var(--silver)"><i class="fa-solid fa-inbox" style="font-size:2.1rem;display:block;margin-bottom:9px"></i><p>${msg}</p></div>`;
const errEl=msg=>`<div style="grid-column:1/-1;text-align:center;padding:52px 20px;color:var(--red)"><i class="fa-solid fa-triangle-exclamation" style="font-size:2.1rem;display:block;margin-bottom:9px"></i><p>${msg}</p></div>`;

async function loadServices(gridId,tabsId){
  const grid=document.getElementById(gridId),tabs=tabsId?document.getElementById(tabsId):null;
  if(!grid)return;
  grid.innerHTML=skels(6);
  try{
    const res=await Api.get('/services');
    const all=res.data||[];
    if(!all.length){grid.innerHTML=empty('No services available.');return;}
    if(tabs){
      const cats=['All',...new Set(all.map(s=>s.category).filter(Boolean))];
      tabs.innerHTML=cats.map((c,i)=>`<button class="svc-tab${i===0?' active':''}" data-cat="${c}">${esc(c)}</button>`).join('');
      tabs.querySelectorAll('.svc-tab').forEach(btn=>btn.addEventListener('click',()=>{tabs.querySelectorAll('.svc-tab').forEach(b=>b.classList.remove('active'));btn.classList.add('active');const cat=btn.dataset.cat;renderSvcs(grid,cat==='All'?all:all.filter(s=>s.category===cat));}));
    }
    renderSvcs(grid,all);
  }catch{grid.innerHTML=errEl('Failed to load services.');}
}
function renderSvcs(grid,data){
  if(!data.length){grid.innerHTML=empty('No services in this category.');return;}
  grid.innerHTML=data.map(s=>`<div class="svc-card aos"><div class="svc-ico"><i class="${esc(s.iconClass||'fa-solid fa-certificate')}"></i></div><h3>${esc(s.title)}</h3><p>${esc(s.description)}</p><a href="contact.html" class="svc-more">Enquire Now <i class="fa-solid fa-arrow-right"></i></a></div>`).join('');
  initAOS();
}

async function loadTraining(gridId){
  const el=document.getElementById(gridId);if(!el)return;
  el.innerHTML=skels(6);
  try{
    const res=await Api.get('/training');
    const data=res.data||[];
    if(!data.length){el.innerHTML=empty('No programs available.');return;}
    el.innerHTML=data.map(t=>`<div class="trn-card aos"><div class="trn-head"><div class="trn-ico"><i class="${esc(t.iconClass||'fa-solid fa-graduation-cap')}"></i></div><h3>${esc(t.title)}</h3></div><div class="trn-body"><p>${esc(t.description)}</p><div class="trn-meta"><div class="trn-mi"><i class="fa-solid fa-clock"></i><span>${esc(t.duration)}</span></div><div class="trn-mi"><i class="fa-solid fa-laptop"></i><span>${esc(t.mode)}</span></div><div class="trn-mi"><i class="fa-solid fa-users"></i><span>${esc(t.targetAudience)}</span></div></div><div class="trn-foot">${t.showPrice!==false?`<div><div class="trn-price">₹${fmtPrice(t.price)}</div><div class="trn-plbl">per participant</div></div>`:'<div></div>'}<a href="contact.html" class="btn btn--gold btn--sm">Enrol</a></div></div></div>`).join('');
    initAOS();
  }catch{el.innerHTML=errEl('Failed to load training.');}
}

async function loadCerts(gridId){
  const el=document.getElementById(gridId);if(!el)return;
  el.innerHTML=skels(6);
  try{
    const res=await Api.get('/certifications');
    const data=res.data||[];
    if(!data.length){el.innerHTML=empty('No certifications available.');return;}
    el.innerHTML=data.map(c=>{
      const benefits=(c.benefits||'').split(',').map(b=>b.trim()).filter(Boolean);
      return`<div class="cert-card aos"><div class="cert-ico"><i class="${esc(c.iconClass||'fa-solid fa-award')}"></i></div><h3>${esc(c.title)}</h3><div class="cert-sub">${esc(c.subtitle)}</div><p>${esc(c.description)}</p>${benefits.length?`<div class="cert-benefits">${benefits.map(b=>`<div class="cert-bi"><i class="fa-solid fa-check-circle"></i><span>${esc(b)}</span></div>`).join('')}</div>`:''}</div>`;
    }).join('');
    initAOS();
  }catch{el.innerHTML=errEl('Failed to load certifications.');}
}

async function loadTestimonials(gridId){
  const el=document.getElementById(gridId);if(!el)return;
  try{
    const res=await Api.get('/testimonials');
    const data=res.data||[];
    const section=document.getElementById('testimonials-section');
    if(!data.length){if(section)section.style.display='none';return;}
    if(section)section.style.display='';
    el.innerHTML=data.map(t=>`<div class="testi-card aos"><div class="testi-stars">${'★'.repeat(Math.min(t.rating||5,5))}</div><div class="testi-text">"${esc(t.content)}"</div><div class="testi-author"><div class="testi-avatar">${esc((t.clientName||'?')[0])}</div><div><div class="testi-name">${esc(t.clientName)}</div><div class="testi-role">${esc(t.designation||'')}${t.company?', '+esc(t.company):''}</div></div></div></div>`).join('');
    initAOS();
  }catch{const section=document.getElementById('testimonials-section');if(section)section.style.display='none';}
}

async function loadFaqs(containerId){
  const el=document.getElementById(containerId);if(!el)return;
  try{
    const res=await Api.get('/faqs');
    const data=res.data||[];
    if(!data.length){el.innerHTML='<p style="text-align:center;color:var(--silver)">No FAQs available.</p>';return;}
    el.innerHTML=data.map(f=>`<div class="faq-item"><button class="faq-btn" onclick="toggleFaq(this)"><span>${esc(f.question)}</span><i class="fa-solid fa-plus"></i></button><div class="faq-body"><p>${esc(f.answer)}</p></div></div>`).join('');
  }catch{}
}

window.toggleFaq=function(btn){const body=btn.nextElementSibling,icon=btn.querySelector('i'),open=body.style.display==='block';body.style.display=open?'none':'block';icon.className=open?'fa-solid fa-plus':'fa-solid fa-minus';icon.style.color='var(--gold)';};

function initForm(){
  const form=document.getElementById('contactForm');if(!form)return;
  const body=document.getElementById('formBody'),ok=document.getElementById('formSuccess'),btn=document.getElementById('submitBtn');
  form.addEventListener('submit',async e=>{e.preventDefault();if(!validateAll(form))return;setLoad(btn,true);
    const d={fullName:form.querySelector('[name=fullName]').value.trim(),email:form.querySelector('[name=email]').value.trim(),phone:form.querySelector('[name=phone]').value.trim(),companyName:form.querySelector('[name=companyName]').value.trim(),serviceInterest:form.querySelector('[name=serviceInterest]').value,message:form.querySelector('[name=message]').value.trim()};
    try{const r=await Api.post('/inquiries',d);if(r.success){if(body)body.style.display='none';if(ok)ok.classList.add('show');}}
    catch(err){const msg=err?.data?.message||'Something went wrong. Please try WhatsApp.';if(err?.data?.data)Object.entries(err.data.data).forEach(([f,m])=>showErr(form.querySelector('[name="'+f+'"]'),m));else showGErr(form,msg);}
    finally{setLoad(btn,false);}
  });
  form.querySelectorAll('input,select,textarea').forEach(f=>{f.addEventListener('blur',()=>validateField(f));f.addEventListener('input',()=>clearErr(f));});
}
function validateAll(form){let ok=true;form.querySelectorAll('[required]').forEach(f=>{if(!validateField(f))ok=false;});return ok;}
function validateField(f){const v=f.value.trim(),n=f.name;let e='';
  if(f.hasAttribute('required')&&!v)e='Required.';
  else if(n==='email'&&v&&!/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(v))e='Enter a valid email.';
  else if(n==='phone'&&v&&!/^[+]?[\d\s\-(). ]{7,20}$/.test(v))e='Enter a valid phone.';
  else if(n==='message'&&v&&v.length<10)e='At least 10 characters.';
  if(e){showErr(f,e);return false;}clearErr(f);return true;
}
function showErr(f,msg){if(!f)return;f.classList.add('err');let e=f.parentElement.querySelector('.f-err');if(!e){e=document.createElement('span');e.className='f-err';f.parentElement.appendChild(e);}e.textContent=msg;e.classList.add('show');}
function clearErr(f){f.classList.remove('err');const e=f.parentElement.querySelector('.f-err');if(e){e.textContent='';e.classList.remove('show');}}
function showGErr(form,msg){let g=form.querySelector('.g-err');if(!g){g=document.createElement('div');g.className='g-err';g.style.cssText='color:var(--red);background:#fff5f5;border:1px solid #fed7d7;padding:11px 14px;border-radius:8px;font-size:.84rem;margin-bottom:13px;';form.prepend(g);}g.textContent=msg;}
function setLoad(btn,loading){if(!btn)return;if(loading){btn.disabled=true;btn._o=btn.innerHTML;btn.innerHTML='<i class="fa-solid fa-spinner fa-spin"></i> Sending…';}else{btn.disabled=false;btn.innerHTML=btn._o||'Send Message';}}


document.addEventListener('DOMContentLoaded',()=>{initNav();initAOS();initSmooth();initWA();initForm();initCounters();});
