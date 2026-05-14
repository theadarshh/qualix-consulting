document.addEventListener('DOMContentLoaded', () => {
  const body = document.getElementById('cert-body');
  body.innerHTML = `
  <section class="section"><div class="container">
    <div class="sec-hdr aos"><div class="eyebrow">Standards</div><h2 class="sec-title">ISO Standards We Specialise In</h2><p class="sec-sub">Deep expertise across the most widely adopted ISO management system standards.</p></div>
    <div class="cert-grid" id="certGrid"></div>
  </div></section>
  <section class="section section--dark"><div class="container">
    <div class="sec-hdr aos"><div class="eyebrow">Business Benefits</div><h2 class="sec-title sec-title--w">Why ISO Certification Matters</h2><p class="sec-sub sec-sub--w">ISO certification creates real, measurable business improvements that drive competitive advantage.</p></div>
    <div class="why-grid">
      <div class="why-card aos"><div class="why-ico"><i class="fa-solid fa-globe"></i></div><h4>Market Access</h4><p>Opens doors to international markets and large enterprise contracts requiring certified suppliers.</p></div>
      <div class="why-card aos"><div class="why-ico"><i class="fa-solid fa-chart-line"></i></div><h4>Improved Efficiency</h4><p>Documented processes reduce waste, rework, and operational inefficiencies — cutting costs.</p></div>
      <div class="why-card aos"><div class="why-ico"><i class="fa-solid fa-star"></i></div><h4>Customer Confidence</h4><p>Demonstrates commitment to quality, safety, and continuous improvement.</p></div>
      <div class="why-card aos"><div class="why-ico"><i class="fa-solid fa-scale-balanced"></i></div><h4>Legal Compliance</h4><p>Aligns with regulatory requirements, helping your organisation stay compliant.</p></div>
      <div class="why-card aos"><div class="why-ico"><i class="fa-solid fa-people-group"></i></div><h4>Employee Engagement</h4><p>Clear roles and processes improve satisfaction, reduce errors, and foster a quality culture.</p></div>
      <div class="why-card aos"><div class="why-ico"><i class="fa-solid fa-shield-check"></i></div><h4>Risk Reduction</h4><p>Risk-based thinking helps identify and mitigate business and compliance risks proactively.</p></div>
    </div>
  </div></section>
  <section class="section section--alt"><div class="container">
    <div class="sec-hdr aos"><div class="eyebrow">Client Benefits</div><h2 class="sec-title">What Our Clients Gain</h2></div>
    <div class="svc-grid">
      ${[['fa-star','Improved Product Quality','Systematic controls deliver consistent, higher-quality products that meet customer specifications every time.'],['fa-face-smile','Reduced Customer Complaints','Root cause analysis and CAPA processes drive down defect rates and customer complaints.'],['fa-sliders','Better Process Control','Defined, documented, and measured processes give management real visibility and control.'],['fa-handshake','Increased Customer Satisfaction','Meeting requirements consistently builds loyalty, repeat business, and positive referrals.'],['fa-globe','International Compliance','ISO certification demonstrates conformance to internationally recognised standards.'],['fa-bolt','Improved Productivity','Streamlined processes, reduced waste, and clear responsibilities drive measurable productivity gains.']].map(([ic,t,d])=>`
      <div class="svc-card aos"><div class="svc-ico"><i class="fa-solid ${ic}"></i></div><h3>${t}</h3><p>${d}</p></div>`).join('')}
    </div>
  </div></section>
  <section class="section"><div class="container">
    <div class="sec-hdr aos"><div class="eyebrow">FAQ</div><h2 class="sec-title">Frequently Asked Questions</h2></div>
    <div id="faqContainer" style="max-width:800px;margin:0 auto"></div>
  </div></section>
  <section style="background:var(--grad-gold);padding:70px 0;text-align:center"><div class="container">
    <h2 style="color:var(--ink);margin-bottom:13px">Start Your Certification Journey Today</h2>
    <p style="color:rgba(11,17,32,.65);max-width:520px;margin:0 auto 30px">Get a free initial consultation and let us map out the fastest, most practical path to your certification.</p>
    <a href="contact.html" class="btn btn--navy btn--lg"><i class="fa-solid fa-phone"></i> Book Free Consultation</a>
  </div></section>`;
  loadCerts('certGrid');
  loadFaqs('faqContainer');
  initAOS();
});
