document.addEventListener('DOMContentLoaded', () => {
  const body = document.getElementById('contact-body');
  body.innerHTML = `
  <section class="section"><div class="container">
    <div class="contact-wrap">
      <div class="c-info aos">
        <div class="eyebrow">Contact Us</div>
        <h2>Let's Discuss Your ISO Goals</h2>
        <p>Whether you're starting your ISO journey, need calibration services, or require manpower support — our consultants will respond within 24 hours.</p>
        <div class="cdetails">
          <div class="cdet"><div class="cdet-ico"><i class="fa-solid fa-phone"></i></div><div class="cdet-text"><strong>Phone</strong><span>9538731673</span></div></div>
          <div class="cdet"><div class="cdet-ico"><i class="fa-solid fa-envelope"></i></div><div class="cdet-text"><strong>Email</strong><span>qualix.2026@gmail.com</span></div></div>
          <div class="cdet"><div class="cdet-ico"><i class="fa-solid fa-map-marker-alt"></i></div><div class="cdet-text"><strong>Office Address</strong><span>No.05, Gurunagara, Hesaraghatta, Bangalore 560088</span></div></div>
          <div class="cdet"><div class="cdet-ico"><i class="fa-solid fa-clock"></i></div><div class="cdet-text"><strong>Business Hours</strong><span>Monday – Saturday: 9:00 AM – 6:00 PM IST</span></div></div>
        </div>
        <a href="https://wa.me/919538731673?text=Hello!%20I%20am%20interested%20in%20QUALIX%20Consulting%20services." target="_blank" class="wa-cta" style="margin-bottom:22px"><i class="fa-brands fa-whatsapp" style="font-size:1.15rem"></i>Chat on WhatsApp</a>
        <div style="background:var(--snow);border-radius:var(--r-lg);padding:20px 24px;border:1px solid var(--mist)">
          <h4 style="font-family:var(--font-b);font-size:.86rem;font-weight:700;color:var(--navy);margin-bottom:13px"><i class="fa-solid fa-circle-check" style="color:var(--gold);margin-right:6px"></i>What Happens Next?</h4>
          <div style="display:flex;flex-direction:column;gap:10px">
            ${[['1','We review your inquiry and match you with the right consultant for your industry.'],['2','You receive a call or email within 24 hours to discuss your specific requirements.'],['3','We provide a free initial consultation and tailored proposal with timeline and cost.']].map(([n,t])=>`<div style="display:flex;align-items:flex-start;gap:10px;font-size:.82rem;color:var(--slate)"><span style="background:var(--gold);color:var(--ink);width:19px;height:19px;border-radius:50%;display:flex;align-items:center;justify-content:center;font-size:.68rem;font-weight:700;flex-shrink:0;margin-top:1px">${n}</span>${t}</div>`).join('')}
          </div>
        </div>
      </div>
      <div class="aos">
        <div class="form-card">
          <h3>Send Us a Message</h3><p class="form-sub">All fields marked * are required.</p>
          <div id="formBody">
            <form id="contactForm" novalidate>
              <div class="form-row">
                <div class="form-group"><label>Full Name *</label><input name="fullName" placeholder="Your full name" required autocomplete="name"><span class="f-err"></span></div>
                <div class="form-group"><label>Email *</label><input type="email" name="email" placeholder="your@email.com" required autocomplete="email"><span class="f-err"></span></div>
              </div>
              <div class="form-row">
                <div class="form-group"><label>Phone</label><input type="tel" name="phone" placeholder="9538731673" autocomplete="tel"><span class="f-err"></span></div>
                <div class="form-group"><label>Company Name</label><input name="companyName" placeholder="Your company" autocomplete="organization"><span class="f-err"></span></div>
              </div>
              <div class="form-group"><label>Service of Interest</label>
                <select name="serviceInterest">
                  <option value="">-- Select a service --</option>
                  <option>ISO 9001 Consulting</option><option>IATF 16949 Consulting</option>
                  <option>AS9100 Consulting</option><option>ISO 14001 Consulting</option>
                  <option>ISO 45001 Consulting</option><option>ISO 13485 Consulting</option>
                  <option>ISO 27001 Consulting</option><option>Integrated Management System (IMS)</option>
                  <option>Calibration Services</option><option>Technical Manpower Services</option>
                  <option>Non-Technical Manpower Services</option><option>Security Manpower Services</option>
                  <option>Training Programs</option><option>Documentation Support</option>
                  <option>Internal Audit Services</option><option>Other / General Inquiry</option>
                </select><span class="f-err"></span>
              </div>
              <div class="form-group"><label>Message *</label>
                <textarea name="message" rows="5" placeholder="Tell us about your organisation, current quality system, and what you'd like to achieve..." required></textarea>
                <span class="f-err"></span>
              </div>
              <button type="submit" id="submitBtn" class="btn btn--gold btn--full btn--lg"><i class="fa-solid fa-paper-plane"></i>Send Message</button>
            </form>
          </div>
          <div class="form-success" id="formSuccess">
            <div class="succ-ico"><i class="fa-solid fa-check"></i></div>
            <h3 style="color:var(--navy);margin-bottom:9px">Message Sent!</h3>
            <p style="color:var(--slate);margin-bottom:22px">Thank you for reaching out. Our consulting team will contact you within 24 hours.</p>
            <a href="https://wa.me/919538731673" target="_blank" class="btn btn--full" style="background:#25D366;color:white;justify-content:center"><i class="fa-brands fa-whatsapp" style="font-size:1.05rem"></i>Also Chat on WhatsApp</a>
          </div>
        </div>
      </div>
    </div>
  </div></section>
  <section style="background:var(--snow);padding:56px 0"><div class="container">
    <div style="background:var(--grad-navy);border-radius:var(--r-xl);padding:48px;display:flex;align-items:center;justify-content:space-between;gap:28px;flex-wrap:wrap;position:relative;overflow:hidden">
      <div style="position:absolute;top:0;left:0;right:0;height:3px;background:var(--grad-gold)"></div>
      <div>
        <h2 style="color:var(--white);font-size:1.75rem;margin-bottom:10px">We Serve Clients Across India</h2>
        <p style="color:rgba(255,255,255,.6);max-width:460px">Based in Bangalore, we provide consulting, training, and manpower services to organisations across India — on-site, hybrid, or fully remote.</p>
        <div style="display:flex;gap:18px;margin-top:20px;flex-wrap:wrap">
          ${['Bangalore','Chennai','Mumbai','Pune','Hyderabad','Delhi NCR'].map(c=>`<span style="display:flex;align-items:center;gap:7px;color:rgba(255,255,255,.7);font-size:.82rem"><i class="fa-solid fa-location-dot" style="color:var(--gold-light)"></i>${c}</span>`).join('')}
        </div>
      </div>
      <div style="display:flex;flex-direction:column;gap:11px;min-width:190px">
        <a href="tel:9538731673" class="btn btn--gold btn--lg" style="justify-content:center"><i class="fa-solid fa-phone"></i>Call Now</a>
        <a href="https://wa.me/919538731673" target="_blank" class="wa-cta"><i class="fa-brands fa-whatsapp" style="font-size:1.05rem"></i>WhatsApp Us</a>
      </div>
    </div>
  </div></section>`;
  initForm();
  initAOS();
});
