package com.qualix.service.admin;

import com.qualix.dto.request.*;
import com.qualix.dto.response.*;
import com.qualix.entity.*;
import com.qualix.exception.*;
import com.qualix.repository.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service @RequiredArgsConstructor @Slf4j
@Transactional
public class AdminServiceManager {

    private final ServiceRepository svcRepo;
    private final TrainingProgramRepository trainRepo;
    private final CertificationRepository certRepo;
    private final TestimonialRepository testiRepo;
    private final InquiryRepository inquiryRepo;
    private final FaqRepository faqRepo;
    private final BlogPostRepository blogRepo;
    private final SiteSettingsRepository settingsRepo;
    /* ── DASHBOARD ── */
    @Transactional(readOnly = true)
    public DashboardStats getDashboardStats() {
        return DashboardStats.builder()
            .totalInquiries(inquiryRepo.count())
            .newInquiries(inquiryRepo.countByStatus(com.qualix.entity.Inquiry.InquiryStatus.NEW))
            .totalServices(svcRepo.count())
            .totalTraining(trainRepo.count())
            .totalTestimonials(testiRepo.countByActiveTrue())
            .totalBlogPosts(blogRepo.count())
            .publishedPosts(blogRepo.countByPublishedTrue())
            .build();
    }

    /* ── SERVICES ── */
    @Transactional(readOnly = true)
    public List<com.qualix.entity.Service> getAllServices() {
        return svcRepo.findAll(Sort.by("displayOrder"));
    }

    public com.qualix.entity.Service createService(ServiceRequest r) {
        com.qualix.entity.Service s = com.qualix.entity.Service.builder()
            .title(r.getTitle()).description(r.getDescription())
            .benefits(r.getBenefits()).process(r.getProcess())
            .iconClass(r.getIconClass()).category(r.getCategory())
            .slug(r.getSlug() != null ? r.getSlug() : slugify(r.getTitle()))
            .displayOrder(r.getDisplayOrder() != null ? r.getDisplayOrder() : 0)
            .active(r.getActive() != null ? r.getActive() : true)
            .featured(r.getFeatured() != null ? r.getFeatured() : false)
            .build();
        return svcRepo.save(s);
    }

    public com.qualix.entity.Service updateService(Long id, ServiceRequest r) {
        var s = svcRepo.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Service", "id", id));
        if (r.getTitle() != null) s.setTitle(r.getTitle());
        if (r.getDescription() != null) s.setDescription(r.getDescription());
        if (r.getBenefits() != null) s.setBenefits(r.getBenefits());
        if (r.getProcess() != null) s.setProcess(r.getProcess());
        if (r.getIconClass() != null) s.setIconClass(r.getIconClass());
        if (r.getCategory() != null) s.setCategory(r.getCategory());
        if (r.getSlug() != null) s.setSlug(r.getSlug());
        if (r.getDisplayOrder() != null) s.setDisplayOrder(r.getDisplayOrder());
        if (r.getActive() != null) s.setActive(r.getActive());
        if (r.getFeatured() != null) s.setFeatured(r.getFeatured());
        return svcRepo.save(s);
    }

    public void deleteService(Long id) {
        if (!svcRepo.existsById(id)) throw new ResourceNotFoundException("Service", "id", id);
        svcRepo.deleteById(id);
    }

    /* ── TRAINING ── */
    @Transactional(readOnly = true)
    public List<TrainingProgram> getAllTraining() {
        return trainRepo.findAll(Sort.by("displayOrder"));
    }

    public TrainingProgram createTraining(TrainingRequest r) {
        return trainRepo.save(TrainingProgram.builder()
            .title(r.getTitle()).description(r.getDescription())
            .duration(r.getDuration()).mode(r.getMode())
            .targetAudience(r.getTargetAudience()).price(r.getPrice())
            .currency(r.getCurrency() != null ? r.getCurrency() : "INR")
            .iconClass(r.getIconClass())
            .active(r.getActive() != null ? r.getActive() : true)
            .displayOrder(r.getDisplayOrder() != null ? r.getDisplayOrder() : 0)
            .showPrice(r.getShowPrice() != null ? r.getShowPrice() : true)
            .build());
    }

    public TrainingProgram updateTraining(Long id, TrainingRequest r) {
        var t = trainRepo.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Training", "id", id));
        if (r.getTitle() != null) t.setTitle(r.getTitle());
        if (r.getDescription() != null) t.setDescription(r.getDescription());
        if (r.getDuration() != null) t.setDuration(r.getDuration());
        if (r.getMode() != null) t.setMode(r.getMode());
        if (r.getTargetAudience() != null) t.setTargetAudience(r.getTargetAudience());
        if (r.getPrice() != null) t.setPrice(r.getPrice());
        if (r.getCurrency() != null) t.setCurrency(r.getCurrency());
        if (r.getIconClass() != null) t.setIconClass(r.getIconClass());
        if (r.getActive() != null) t.setActive(r.getActive());
        if (r.getDisplayOrder() != null) t.setDisplayOrder(r.getDisplayOrder());
        if (r.getShowPrice() != null) t.setShowPrice(r.getShowPrice());
        return trainRepo.save(t);
    }

    public void deleteTraining(Long id) {
        if (!trainRepo.existsById(id)) throw new ResourceNotFoundException("Training", "id", id);
        trainRepo.deleteById(id);
    }

    /* ── TESTIMONIALS ── */
    @Transactional(readOnly = true)
    public List<Testimonial> getAllTestimonials() {
        return testiRepo.findAll(Sort.by("displayOrder"));
    }

    public Testimonial createTestimonial(TestimonialRequest r) {
        return testiRepo.save(Testimonial.builder()
            .clientName(r.getClientName()).designation(r.getDesignation())
            .company(r.getCompany()).industry(r.getIndustry())
            .content(r.getContent())
            .rating(r.getRating() != null ? r.getRating() : 5)
            .active(r.getActive() != null ? r.getActive() : true)
            .displayOrder(r.getDisplayOrder() != null ? r.getDisplayOrder() : 0)
            .build());
    }

    public Testimonial updateTestimonial(Long id, TestimonialRequest r) {
        var t = testiRepo.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Testimonial", "id", id));
        if (r.getClientName() != null) t.setClientName(r.getClientName());
        if (r.getDesignation() != null) t.setDesignation(r.getDesignation());
        if (r.getCompany() != null) t.setCompany(r.getCompany());
        if (r.getIndustry() != null) t.setIndustry(r.getIndustry());
        if (r.getContent() != null) t.setContent(r.getContent());
        if (r.getRating() != null) t.setRating(r.getRating());
        if (r.getActive() != null) t.setActive(r.getActive());
        if (r.getDisplayOrder() != null) t.setDisplayOrder(r.getDisplayOrder());
        return testiRepo.save(t);
    }

    public void deleteTestimonial(Long id) {
        if (!testiRepo.existsById(id)) throw new ResourceNotFoundException("Testimonial", "id", id);
        testiRepo.deleteById(id);
    }

    /* ── FAQs ── */
    @Transactional(readOnly = true)
    public List<Faq> getAllFaqs() { return faqRepo.findAll(Sort.by("displayOrder")); }

    public Faq createFaq(FaqRequest r) {
        return faqRepo.save(Faq.builder().question(r.getQuestion()).answer(r.getAnswer())
            .category(r.getCategory())
            .displayOrder(r.getDisplayOrder() != null ? r.getDisplayOrder() : 0)
            .active(r.getActive() != null ? r.getActive() : true).build());
    }

    public Faq updateFaq(Long id, FaqRequest r) {
        var f = faqRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("FAQ","id",id));
        if (r.getQuestion() != null) f.setQuestion(r.getQuestion());
        if (r.getAnswer() != null) f.setAnswer(r.getAnswer());
        if (r.getCategory() != null) f.setCategory(r.getCategory());
        if (r.getDisplayOrder() != null) f.setDisplayOrder(r.getDisplayOrder());
        if (r.getActive() != null) f.setActive(r.getActive());
        return faqRepo.save(f);
    }

    public void deleteFaq(Long id) {
        if (!faqRepo.existsById(id)) throw new ResourceNotFoundException("FAQ","id",id);
        faqRepo.deleteById(id);
    }

    /* ── INQUIRIES ── */
    @Transactional(readOnly = true)
    public PageResponse<com.qualix.entity.Inquiry> getInquiries(int page, int size, String status, String q) {
        Pageable pageable = PageRequest.of(page, size);
        Page<com.qualix.entity.Inquiry> result;
        if (q != null && !q.isBlank()) {
            result = inquiryRepo.search(q.trim(), pageable);
        } else if (status != null && !status.isBlank()) {
            result = inquiryRepo.findByStatusOrderByCreatedAtDesc(
                com.qualix.entity.Inquiry.InquiryStatus.valueOf(status.toUpperCase()), pageable);
        } else {
            result = inquiryRepo.findAllByOrderByCreatedAtDesc(pageable);
        }
        return PageResponse.<com.qualix.entity.Inquiry>builder()
            .content(result.getContent()).page(result.getNumber())
            .size(result.getSize()).totalElements(result.getTotalElements())
            .totalPages(result.getTotalPages()).last(result.isLast()).build();
    }

    public com.qualix.entity.Inquiry updateInquiryStatus(Long id, InquiryStatusRequest r) {
        var i = inquiryRepo.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Inquiry","id",id));
        if (r.getStatus() != null)
            i.setStatus(com.qualix.entity.Inquiry.InquiryStatus.valueOf(r.getStatus().toUpperCase()));
        if (r.getAdminNotes() != null) i.setAdminNotes(r.getAdminNotes());
        return inquiryRepo.save(i);
    }

    public void deleteInquiry(Long id) {
        if (!inquiryRepo.existsById(id)) throw new ResourceNotFoundException("Inquiry","id",id);
        inquiryRepo.deleteById(id);
    }

    /* ── BLOG ── */
    @Transactional(readOnly = true)
    public List<BlogPost> getAllPosts() { return blogRepo.findAll(Sort.by(Sort.Direction.DESC,"createdAt")); }

    public BlogPost createPost(BlogRequest r) {
        String slug = r.getSlug() != null ? r.getSlug() : slugify(r.getTitle());
        if (blogRepo.findBySlug(slug).isPresent()) slug = slug + "-" + System.currentTimeMillis();
        return blogRepo.save(BlogPost.builder()
            .title(r.getTitle()).slug(slug).excerpt(r.getExcerpt())
            .content(r.getContent()).category(r.getCategory()).tags(r.getTags())
            .featuredImage(r.getFeaturedImage()).metaTitle(r.getMetaTitle())
            .metaDescription(r.getMetaDescription())
            .published(r.getPublished() != null ? r.getPublished() : false)
            .featured(r.getFeatured() != null ? r.getFeatured() : false)
            .build());
    }

    public BlogPost updatePost(Long id, BlogRequest r) {
        var p = blogRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Post","id",id));
        if (r.getTitle() != null) p.setTitle(r.getTitle());
        if (r.getSlug() != null) p.setSlug(r.getSlug());
        if (r.getExcerpt() != null) p.setExcerpt(r.getExcerpt());
        if (r.getContent() != null) p.setContent(r.getContent());
        if (r.getCategory() != null) p.setCategory(r.getCategory());
        if (r.getTags() != null) p.setTags(r.getTags());
        if (r.getFeaturedImage() != null) p.setFeaturedImage(r.getFeaturedImage());
        if (r.getMetaTitle() != null) p.setMetaTitle(r.getMetaTitle());
        if (r.getMetaDescription() != null) p.setMetaDescription(r.getMetaDescription());
        if (r.getPublished() != null) p.setPublished(r.getPublished());
        if (r.getFeatured() != null) p.setFeatured(r.getFeatured());
        return blogRepo.save(p);
    }

    public void deletePost(Long id) {
        if (!blogRepo.existsById(id)) throw new ResourceNotFoundException("Post","id",id);
        blogRepo.deleteById(id);
    }

    /* ── SETTINGS ── */
    @Transactional(readOnly = true)
    public List<SiteSettings> getAllSettings() { return settingsRepo.findAll(); }

    public SiteSettings upsertSetting(String key, String value, String description, String category) {
        var s = settingsRepo.findBySettingKey(key).orElse(
            SiteSettings.builder().settingKey(key).build());
        s.setSettingValue(value);
        if (description != null) s.setDescription(description);
        if (category != null) s.setCategory(category);
        return settingsRepo.save(s);
    }

    /* ── UTILS ── */
    private String slugify(String title) {
        if (title == null) return "service-" + System.currentTimeMillis();
        return title.toLowerCase().replaceAll("[^a-z0-9]+", "-")
            .replaceAll("^-|-$", "");
    }
}
