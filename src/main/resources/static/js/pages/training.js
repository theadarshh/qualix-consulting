document.addEventListener('DOMContentLoaded', () => {
  const body = document.getElementById('training-body');
  body.innerHTML = `
  <div style="background:var(--snow);padding:34px 0;border-bottom:1px solid var(--mist)">
    <div class="container"><div style="display:grid;grid-template-columns:repeat(4,1fr);gap:18px">
      ${[['fa-laptop','Online & Offline','Flexible delivery modes'],['fa-certificate','Certified Training','Recognised certificates issued'],['fa-chalkboard-user','Expert Trainers','Certified lead auditors'],['fa-users','Group Discounts','Special rates for teams']].map(([ic,t,s])=>`
      <div class="aos" style="display:flex;align-items:center;gap:13px">
        <div style="width:44px;height:44px;background:var(--navy);border-radius:var(--r-md);display:flex;align-items:center;justify-content:center;color:var(--gold-light);font-size:1rem;flex-shrink:0"><i class="fa-solid ${ic}"></i></div>
        <div><strong style="display:block;font-size:.855rem;color:var(--navy);font-family:var(--font-b)">${t}</strong><span style="font-size:.74rem;color:var(--silver)">${s}</span></div>
      </div>`).join('')}
    </div></div>
  </div>
  <section class="section"><div class="container">
    <div class="sec-hdr aos"><div class="eyebrow">Training Catalog</div><h2 class="sec-title">Explore Our Training Programs</h2><p class="sec-sub">From awareness sessions to in-depth auditor certification — practical training for all levels.</p></div>
    <div class="training-grid" id="trnGrid"></div>
  </div></section>
  <section class="section section--dark"><div class="container">
    <div style="display:grid;grid-template-columns:1fr 1fr;gap:56px;align-items:center">
      <div class="aos">
        <div class="eyebrow" style="justify-content:flex-start;color:var(--gold-light)"><span style="width:22px;height:1px;background:var(--gold);opacity:.5"></span>Corporate Training</div>
        <h2 style="color:var(--white);margin:14px 0 12px">Custom In-House Training for Your Team</h2>
        <p style="color:rgba(255,255,255,.62);margin-bottom:20px">Customised in-house training tailored to your industry, processes, and team. Conducted at your premises or online — with practical exercises using your actual documentation.</p>
        <ul style="display:flex;flex-direction:column;gap:10px;margin-bottom:28px">
          ${['Content customised to your industry and processes','Conducted at your facility or live online','Group discounts for 10+ participants','Post-training support and resources included','Certificates issued to all participants'].map(t=>`<li style="display:flex;align-items:center;gap:9px;color:rgba(255,255,255,.74);font-size:.86rem"><i class="fa-solid fa-check-circle" style="color:var(--gold-light)"></i>${t}</li>`).join('')}
        </ul>
        <a href="contact.html" class="btn btn--gold btn--lg"><i class="fa-solid fa-building"></i> Request Corporate Training</a>
      </div>
      <div class="aos" style="display:flex;flex-direction:column;gap:13px">
        ${[['fa-users','Group Training','5–100 participants · Customised schedule'],['fa-laptop','Virtual Training','Live online · Recording available · Any location'],['fa-industry','On-Site Training','At your facility · Floor exercises · Real scenarios'],['fa-file-certificate','Certification Prep','Lead auditor exam prep · Simulation exercises']].map(([ic,t,s])=>`
        <div class="hcard"><div class="hcard-icon"><i class="fa-solid ${ic}"></i></div><div><p class="hcard-h">${t}</p><p class="hcard-p">${s}</p></div></div>`).join('')}
      </div>
    </div>
  </div></section>
  <section class="section section--alt"><div class="container">
    <div class="sec-hdr aos"><div class="eyebrow">Full Catalog</div><h2 class="sec-title">All Training Programs at a Glance</h2></div>
    <div style="display:grid;grid-template-columns:1fr 1fr;gap:22px">
      <div class="svc-card aos"><div class="svc-ico"><i class="fa-solid fa-graduation-cap"></i></div><h3>Quality &amp; Audit Training</h3>
        <ul style="margin-top:13px;display:flex;flex-direction:column;gap:7px">
          ${['Internal Auditor Training (2 Days)','Root Cause Analysis – 8D, Fishbone, 5-Why (1 Day)','Core Tools – APQP / PPAP / FMEA / MSA / SPC (3 Days)','Statistical Process Control – SPC (1 Day)','Measurement System Analysis – MSA (1 Day)','FMEA (AIAG-VDA 2019) (1 Day)'].map(i=>`<li style="display:flex;align-items:center;gap:8px;font-size:.83rem;color:var(--slate)"><i class="fa-solid fa-check-circle" style="color:var(--gold);font-size:.74rem"></i>${i}</li>`).join('')}
        </ul>
      </div>
      <div class="svc-card aos"><div class="svc-ico"><i class="fa-solid fa-arrows-spin"></i></div><h3>Operational Excellence Training</h3>
        <ul style="margin-top:13px;display:flex;flex-direction:column;gap:7px">
          ${['5S Workplace Organisation (1 Day)','Kaizen Awareness & Implementation (1 Day)','Lean Manufacturing (2 Days)','Poka-Yoke – Error Proofing (1 Day)','Value Stream Mapping (1 Day)','Total Productive Maintenance – TPM (1 Day)'].map(i=>`<li style="display:flex;align-items:center;gap:8px;font-size:.83rem;color:var(--slate)"><i class="fa-solid fa-check-circle" style="color:var(--gold);font-size:.74rem"></i>${i}</li>`).join('')}
        </ul>
      </div>
    </div>
  </div></section>`;
  loadTraining('trnGrid');
  initAOS();
});
