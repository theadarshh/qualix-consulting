document.addEventListener('DOMContentLoaded', () => {
  const body = document.getElementById('services-body');
  body.innerHTML = `
  <section class="section">
    <div class="container">
      <div class="sec-hdr aos"><div class="eyebrow">What We Offer</div>
        <h2 class="sec-title">Comprehensive Consulting Solutions</h2>
        <p class="sec-sub">Browse all services by category or view the full list below.</p>
      </div>
      <div id="svcTabs" class="svc-tabs"></div>
      <div class="svc-grid" id="svcGrid"></div>
    </div>
  </section>
  <section class="section section--alt">
    <div class="container">
      <div class="sec-hdr aos"><div class="eyebrow">Documentation &amp; Audit</div>
        <h2 class="sec-title">Documentation &amp; Audit Support</h2>
        <p class="sec-sub">Complete documentation and audit support to ensure your systems are compliant and audit-ready.</p>
      </div>
      <div style="display:grid;grid-template-columns:1fr 1fr;gap:24px">
        <div class="svc-card aos">
          <div class="svc-ico"><i class="fa-solid fa-file-lines"></i></div><h3>Documentation Support</h3>
          <ul style="margin-top:14px;display:flex;flex-direction:column;gap:8px">
            ${['Quality Manual','SOP Preparation','Work Instructions','Process Flow Charts','Control Plans','PPAP Documentation','APQP Documentation','Risk Assessment','Formats & Registers'].map(i=>`<li style="display:flex;align-items:center;gap:8px;font-size:.84rem;color:var(--slate)"><i class="fa-solid fa-check-circle" style="color:var(--gold);font-size:.76rem"></i>${i}</li>`).join('')}
          </ul>
        </div>
        <div class="svc-card aos">
          <div class="svc-ico"><i class="fa-solid fa-magnifying-glass-chart"></i></div><h3>Audit Support</h3>
          <ul style="margin-top:14px;display:flex;flex-direction:column;gap:8px">
            ${['Internal Audits','Supplier Audits (2nd party)','Process Audits','Product Audits','Certification Audit Support','Customer Audit Preparation','Gap Analysis & Assessment','CAPA Implementation','Management Review Facilitation'].map(i=>`<li style="display:flex;align-items:center;gap:8px;font-size:.84rem;color:var(--slate)"><i class="fa-solid fa-check-circle" style="color:var(--gold);font-size:.76rem"></i>${i}</li>`).join('')}
          </ul>
        </div>
      </div>
    </div>
  </section>
  <section class="section section--dark">
    <div class="container">
      <div class="sec-hdr aos"><div class="eyebrow">How We Work</div><h2 class="sec-title sec-title--w">Our Consulting Process</h2></div>
      <div style="max-width:840px;margin:0 auto;display:flex;flex-direction:column;gap:0">
        ${[
          ['01','Initial Consultation & Scope','Free consultation to understand your business, existing quality practices, and certification goals. We agree on scope, timeline, and project roadmap.'],
          ['02','Gap Analysis & Assessment','Comprehensive gap analysis against the target ISO standard — identifying non-conformances, documentation gaps, and process improvement areas.'],
          ['03','Documentation & Implementation','We develop all required QMS documentation and support your team in correct implementation across all processes and departments.'],
          ['04','Training & Awareness','Employee awareness training, management representative training, and internal auditor training to ensure your team owns the system.'],
          ['05','Internal Audit & Management Review','Comprehensive internal audit, CAPA implementation, and management review facilitation before the certification body audit.'],
          ['06','Certification Audit Support','We stay by your side during Stage 1 and Stage 2 audits, address findings, and ensure successful certification.'],
        ].map(([n,t,d],i)=>`
        <div class="aos" style="display:flex;gap:26px;align-items:flex-start;padding:26px 0;border-bottom:1px solid rgba(255,255,255,${i<5?.08:0})">
          <div style="width:50px;height:50px;background:${i%2===0?'var(--grad-gold)':'rgba(201,146,42,.2)'};border:${i%2===1?'1px solid rgba(201,146,42,.35)':'none'};border-radius:50%;display:flex;align-items:center;justify-content:center;color:${i%2===0?'var(--ink)':'var(--gold-light)'};font-weight:700;font-size:1rem;flex-shrink:0">${n}</div>
          <div><h3 style="color:var(--white);font-size:1.08rem;margin-bottom:6px">${t}</h3><p style="color:rgba(255,255,255,.56)">${d}</p></div>
        </div>`).join('')}
      </div>
    </div>
  </section>
  <section style="background:var(--grad-gold);padding:70px 0;text-align:center">
    <div class="container">
      <h2 style="color:var(--ink);margin-bottom:13px">Need a Custom Consulting Solution?</h2>
      <p style="color:rgba(11,17,32,.65);max-width:520px;margin:0 auto 30px">Contact us for a tailored proposal that fits your industry, size, and goals.</p>
      <a href="contact.html" class="btn btn--navy btn--lg"><i class="fa-solid fa-paper-plane"></i> Request a Proposal</a>
    </div>
  </section>`;
  loadServices('svcGrid','svcTabs');
  initAOS();
});
