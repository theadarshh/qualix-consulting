package com.qualix.config;

import com.qualix.entity.*;
import com.qualix.repository.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Component @RequiredArgsConstructor @Slf4j
public class DataInitializer implements CommandLineRunner {

    private final AdminUserRepository adminRepo;
    private final ServiceRepository svcRepo;
    private final TrainingProgramRepository trainRepo;
    private final CertificationRepository certRepo;
    private final FaqRepository faqRepo;
    private final SiteSettingsRepository settingsRepo;
    private final PasswordEncoder encoder;

    @Value("${app.admin.default-email}")
    private String adminEmail;
    @Value("${app.admin.default-password}")
    private String adminPassword;

    @Override
    public void run(String... args) {
        seedAdmin();
        seedSettings();
        seedServices();
        seedTraining();
        seedCertifications();
        seedFaqs();
        log.info("QUALIX v3 — database seeded.");
    }

    private void seedAdmin() {
        if (adminRepo.existsByEmail(adminEmail)) return;
        adminRepo.save(AdminUser.builder()
            .email(adminEmail).password(encoder.encode(adminPassword))
            .fullName("QUALIX Administrator").role("ADMIN").active(true).build());
        log.info("Admin created: {}", adminEmail);
    }

    private void seedSettings() {
        if (settingsRepo.count() > 0) return;
        Map<String,String[]> settings = Map.of(
            "site_name",         new String[]{"QUALIX Consulting", "Site name", "general"},
            "site_tagline",      new String[]{"Guiding Your Business Towards Quality, Compliance & Certification Excellence.", "Tagline", "general"},
            "contact_phone",     new String[]{"9538731673", "Contact phone", "contact"},
            "contact_email",     new String[]{"qualix.2026@gmail.com", "Contact email", "contact"},
            "contact_address",   new String[]{"No.05, Gurunagara, Hesaraghatta, Bangalore 560088", "Address", "contact"},
            "wa_number",         new String[]{"919538731673", "WhatsApp number with country code", "contact"},
            "meta_description",  new String[]{"Professional ISO Consulting, Calibration Services and Manpower Services in Bangalore, India.", "Default meta description", "seo"},
            "testimonials_visible", new String[]{"false", "Show testimonials section on frontend", "display"}
        );
        settings.forEach((k, v) -> settingsRepo.save(SiteSettings.builder()
            .settingKey(k).settingValue(v[0]).description(v[1]).category(v[2]).build()));
    }

    private void seedServices() {
        if (svcRepo.count() > 0) return;
        List<Service> svcs = List.of(
            svc("ISO 9001 – Quality Management System",
                "End-to-end Quality Management System implementation, documentation, training, internal audit and certification support. We guide your organisation from gap analysis through to successful third-party certification.",
                "Enhanced credibility,Improved processes,Customer satisfaction,Risk management,Global market access",
                "fa-solid fa-certificate", "ISO Certification", "iso-9001", 1, true),
            svc("IATF 16949 – Automotive QMS",
                "Specialised automotive quality management consulting covering IATF 16949 requirements, core tools integration (APQP, PPAP, FMEA, MSA, SPC), and customer-specific requirements for Tier 1 and Tier 2 suppliers.",
                "OEM supplier approval,Defect reduction,Core tools compliance,Customer confidence,Competitive edge",
                "fa-solid fa-car", "ISO Certification", "iatf-16949", 2, true),
            svc("AS9100 – Aerospace QMS",
                "Aerospace quality management consulting for design, manufacturing and MRO organisations. Full AS9100 Rev D implementation, internal audit and certification guidance for aerospace supply chain.",
                "Aerospace market access,Regulatory compliance,Defect prevention,Safety assurance,Supply chain trust",
                "fa-solid fa-jet-fighter", "ISO Certification", "as9100", 3, true),
            svc("ISO 14001 – Environmental Management",
                "Environmental Management System consulting to help organisations identify environmental aspects, ensure legal compliance, reduce impact, and achieve ISO 14001 certification.",
                "Environmental compliance,Reduced waste,Cost savings,Legal adherence,Brand reputation",
                "fa-solid fa-leaf", "ISO Certification", "iso-14001", 4, false),
            svc("ISO 45001 – Occupational Health & Safety",
                "OH&S Management System implementation to reduce workplace risks, ensure legal compliance, and build a strong safety culture. Full gap analysis, documentation, training, and audit support.",
                "Accident prevention,Legal compliance,Employee wellbeing,Insurance savings,Safety culture",
                "fa-solid fa-shield-halved", "ISO Certification", "iso-45001", 5, false),
            svc("ISO 13485 – Medical Devices QMS",
                "Quality management consulting for medical device manufacturers and suppliers. Full ISO 13485 implementation, regulatory documentation, and certification audit support.",
                "Regulatory approval,Market access,Patient safety,Customer confidence,Audit readiness",
                "fa-solid fa-heart-pulse", "ISO Certification", "iso-13485", 6, false),
            svc("ISO 27001 – Information Security",
                "Information Security Management System consulting to protect your organisation's data assets. Risk assessment, controls implementation, documentation, and ISO 27001 certification support.",
                "Data security,Risk reduction,Customer trust,Regulatory compliance,Competitive advantage",
                "fa-solid fa-lock", "ISO Certification", "iso-27001", 7, false),
            svc("Integrated Management System (IMS)",
                "Combined ISO 9001 + ISO 14001 + ISO 45001 Integrated Management System to streamline documentation, reduce audit burden, and demonstrate commitment to quality, environment, and safety simultaneously.",
                "Unified system,Reduced costs,Single audit,Comprehensive compliance,Operational excellence",
                "fa-solid fa-layer-group", "ISO Certification", "ims", 8, false),
            svc("Calibration Services",
                "Calibration services through NABL-accredited laboratories for measuring instruments and test equipment. Ensures traceability, accuracy, and compliance with ISO and customer requirements.",
                "Measurement accuracy,NABL accreditation,Traceability,Customer compliance,Regulatory adherence",
                "fa-solid fa-ruler-combined", "Calibration", "calibration", 9, true),
            svc("Technical Manpower Services",
                "Supply of skilled technical manpower — quality engineers, production supervisors, inspection technicians, and process engineers for manufacturing and engineering industries.",
                "Skilled workforce,Flexible staffing,Cost efficiency,Domain expertise,Quick deployment",
                "fa-solid fa-users-gear", "Manpower", "technical-manpower", 10, false),
            svc("Non-Technical Manpower Services",
                "Staffing solutions for administrative, data entry, back-office, logistics support, and general operations roles. Flexible, reliable, and cost-effective manpower supply.",
                "Flexible workforce,Cost savings,Reliable staff,Quick onboarding,Reduced HR burden",
                "fa-solid fa-people-group", "Manpower", "non-technical-manpower", 11, false),
            svc("Security Manpower Services",
                "Trained and professional security personnel for industrial facilities, warehouses, offices, and manufacturing plants. Vetted, uniformed, and supervised security teams.",
                "Facility security,Professional guards,24x7 coverage,Incident management,Peace of mind",
                "fa-solid fa-shield-check", "Manpower", "security-manpower", 12, false)
        );
        svcRepo.saveAll(svcs);
        log.info("Seeded {} services", svcs.size());
    }

    private Service svc(String title, String desc, String benefits, String icon, String cat, String slug, int order, boolean featured) {
        return Service.builder().title(title).description(desc).benefits(benefits)
            .iconClass(icon).category(cat).slug(slug)
            .displayOrder(order).active(true).featured(featured).build();
    }

    private void seedTraining() {
        if (trainRepo.count() > 0) return;
        List<TrainingProgram> progs = List.of(
            train("Internal Auditor Training", "Comprehensive internal auditor training covering ISO audit principles, planning, execution, reporting, and CAPA. Practical exercises with real-world scenarios.", "2 Days", "Online / Offline", "Quality Managers, MR, Process Owners, Auditors", 8000, "fa-solid fa-magnifying-glass-chart", 1),
            train("5S Workplace Organisation", "Practical 5S training — Sort, Set in Order, Shine, Standardise, Sustain. Case studies and implementation roadmap for shop floor and office.", "1 Day", "Online / Offline", "All Employees, Team Leaders, Supervisors", 4000, "fa-solid fa-broom", 2),
            train("Kaizen Awareness Training", "Kaizen and continuous improvement awareness — identify waste, implement improvements, and build a culture of operational excellence.", "1 Day", "Online / Offline", "All Employees, Production & Quality Teams", 4500, "fa-solid fa-arrows-spin", 3),
            train("Root Cause Analysis", "In-depth RCA training — 8D methodology, Fishbone, 5-Why analysis, Is/Is-Not, and effective CAPA writing. Practical exercises included.", "1 Day", "Online / Offline", "Quality Engineers, Production Managers, Team Leaders", 5000, "fa-solid fa-diagram-project", 4),
            train("Core Tools: APQP / PPAP / FMEA / MSA / SPC", "Full automotive core tools training covering APQP, PPAP, FMEA (AIAG-VDA), MSA (Gauge R&R), and SPC. Essential for IATF 16949.", "3 Days", "Online / Offline", "Quality, Engineering & Production Teams in Automotive", 15000, "fa-solid fa-gears", 5),
            train("Lean Manufacturing", "Lean principles and tools — VSM, 7 wastes, pull systems, kanban, SMED, and lean metrics. Theory and practical exercises.", "2 Days", "Online / Offline", "Production, Engineering & Operations Teams", 9000, "fa-solid fa-chart-line", 6),
            train("Poka-Yoke Awareness", "Error-proofing awareness — Poka-Yoke principles, mistake-proofing techniques, and how to design processes that prevent human errors.", "1 Day", "Online / Offline", "Production, Quality & Design Teams", 4000, "fa-solid fa-screwdriver-wrench", 7)
        );
        trainRepo.saveAll(progs);
        log.info("Seeded {} training programs", progs.size());
    }

    private TrainingProgram train(String title, String desc, String dur, String mode, String audience, int price, String icon, int order) {
        return TrainingProgram.builder().title(title).description(desc).duration(dur).mode(mode)
            .targetAudience(audience).price(new BigDecimal(price)).currency("INR")
            .iconClass(icon).active(true).displayOrder(order).build();
    }

    private void seedCertifications() {
        if (certRepo.count() > 0) return;
        List<Certification> certs = List.of(
            cert("ISO 9001:2015", "Quality Management System", "The world's most recognised QMS standard. Demonstrates ability to consistently deliver products and services meeting customer and regulatory requirements.", "Improved product quality,Customer satisfaction,Process efficiency,Global market access,Risk management", "fa-solid fa-award", 1),
            cert("IATF 16949:2016", "Automotive Quality Management", "The global quality management standard for automotive supply chain. Mandatory for Tier 1 and Tier 2 automotive suppliers with customer-specific requirements.", "OEM supplier approval,Defect reduction,Core tools compliance,Customer confidence,Competitive edge", "fa-solid fa-car", 2),
            cert("AS9100 Rev D", "Aerospace Quality Management", "The international QMS standard for aviation, space, and defence. Essential for organisations supplying to aerospace primes and OEMs globally.", "Aerospace market access,Regulatory compliance,Defect prevention,Safety assurance,Supply chain trust", "fa-solid fa-jet-fighter", 3),
            cert("ISO 14001:2015", "Environmental Management System", "Sets criteria for an effective EMS. Demonstrates commitment to environmental responsibility, legal compliance, and sustainable business practices.", "Environmental compliance,Waste reduction,Cost savings,Legal adherence,Brand reputation", "fa-solid fa-globe", 4),
            cert("ISO 45001:2018", "Occupational Health & Safety", "The world's first international OH&S management standard. Provides a framework to prevent work-related injury, ill health, and fatalities.", "Accident prevention,Legal compliance,Employee wellbeing,Insurance savings,Safety culture", "fa-solid fa-helmet-safety", 5),
            cert("ISO 13485:2016", "Medical Devices QMS", "QMS standard for medical device manufacturers and service organisations. Required by regulators and customers in the global medical devices industry.", "Regulatory approval,Market access,Patient safety,Customer confidence,Audit readiness", "fa-solid fa-heart-pulse", 6)
        );
        certRepo.saveAll(certs);
        log.info("Seeded {} certifications", certs.size());
    }

    private Certification cert(String title, String sub, String desc, String benefits, String icon, int order) {
        return Certification.builder().title(title).subtitle(sub).description(desc).benefits(benefits)
            .iconClass(icon).displayOrder(order).active(true).build();
    }

    private void seedFaqs() {
        if (faqRepo.count() > 0) return;
        List<Faq> faqs = List.of(
            Faq.builder().question("How long does ISO certification take?").answer("Typically 3–6 months for small to medium organisations, and 6–12 months for larger or more complex ones. Our streamlined methodology minimises the timeline without compromising quality.").category("General").displayOrder(1).active(true).build(),
            Faq.builder().question("What is the cost of ISO consulting?").answer("Consulting fees vary based on organisation size, scope, and standard. We provide customised proposals after a free initial assessment. Contact us for a no-obligation quotation.").category("General").displayOrder(2).active(true).build(),
            Faq.builder().question("Can we get multiple ISO certifications together?").answer("Yes. We specialise in Integrated Management Systems (IMS) combining ISO 9001, ISO 14001, and ISO 45001 into a single unified system — reducing effort, cost, and audit complexity.").category("General").displayOrder(3).active(true).build(),
            Faq.builder().question("Do you support post-certification surveillance?").answer("Yes. ISO requires annual surveillance audits and recertification every 3 years. We offer maintenance support to sustain your QMS and prepare for surveillance audits.").category("General").displayOrder(4).active(true).build(),
            Faq.builder().question("Do you help select the certification body?").answer("Yes. We work with multiple accredited certification bodies and recommend the most suitable one based on your industry, customer requirements, location, and budget.").category("General").displayOrder(5).active(true).build(),
            Faq.builder().question("Is training included in the consulting package?").answer("Yes. Employee awareness training, management representative training, and internal auditor training are included in our standard consulting packages.").category("Training").displayOrder(1).active(true).build()
        );
        faqRepo.saveAll(faqs);
        log.info("Seeded {} FAQs", faqs.size());
    }
}
