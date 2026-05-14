package com.qualix.controller.admin;

import com.qualix.dto.request.*;
import com.qualix.dto.response.*;
import com.qualix.entity.*;
import com.qualix.service.admin.AdminServiceManager;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/admin")
@RequiredArgsConstructor
public class AdminController {

    private final AdminServiceManager mgr;

    /* ── DASHBOARD ── */
    @GetMapping("/dashboard")
    public ResponseEntity<ApiResponse<DashboardStats>> dashboard() {
        return ResponseEntity.ok(ApiResponse.ok(mgr.getDashboardStats()));
    }

    /* ── SERVICES ── */
    @GetMapping("/services")
    public ResponseEntity<ApiResponse<List<Service>>> listServices() {
        return ResponseEntity.ok(ApiResponse.ok(mgr.getAllServices()));
    }

    @PostMapping("/services")
    public ResponseEntity<ApiResponse<Service>> createService(@Valid @RequestBody ServiceRequest r) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok(mgr.createService(r), "Service created"));
    }

    @PutMapping("/services/{id}")
    public ResponseEntity<ApiResponse<Service>> updateService(@PathVariable Long id, @RequestBody ServiceRequest r) {
        return ResponseEntity.ok(ApiResponse.ok(mgr.updateService(id, r), "Service updated"));
    }

    @DeleteMapping("/services/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteService(@PathVariable Long id) {
        mgr.deleteService(id); return ResponseEntity.ok(ApiResponse.ok(null, "Service deleted"));
    }

    /* ── TRAINING ── */
    @GetMapping("/training")
    public ResponseEntity<ApiResponse<List<TrainingProgram>>> listTraining() {
        return ResponseEntity.ok(ApiResponse.ok(mgr.getAllTraining()));
    }

    @PostMapping("/training")
    public ResponseEntity<ApiResponse<TrainingProgram>> createTraining(@Valid @RequestBody TrainingRequest r) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok(mgr.createTraining(r), "Training created"));
    }

    @PutMapping("/training/{id}")
    public ResponseEntity<ApiResponse<TrainingProgram>> updateTraining(@PathVariable Long id, @RequestBody TrainingRequest r) {
        return ResponseEntity.ok(ApiResponse.ok(mgr.updateTraining(id, r), "Training updated"));
    }

    @DeleteMapping("/training/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteTraining(@PathVariable Long id) {
        mgr.deleteTraining(id); return ResponseEntity.ok(ApiResponse.ok(null, "Training deleted"));
    }

    /* ── TESTIMONIALS ── */
    @GetMapping("/testimonials")
    public ResponseEntity<ApiResponse<List<Testimonial>>> listTestimonials() {
        return ResponseEntity.ok(ApiResponse.ok(mgr.getAllTestimonials()));
    }

    @PostMapping("/testimonials")
    public ResponseEntity<ApiResponse<Testimonial>> createTestimonial(@Valid @RequestBody TestimonialRequest r) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok(mgr.createTestimonial(r), "Testimonial created"));
    }

    @PutMapping("/testimonials/{id}")
    public ResponseEntity<ApiResponse<Testimonial>> updateTestimonial(@PathVariable Long id, @RequestBody TestimonialRequest r) {
        return ResponseEntity.ok(ApiResponse.ok(mgr.updateTestimonial(id, r), "Testimonial updated"));
    }

    @DeleteMapping("/testimonials/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteTestimonial(@PathVariable Long id) {
        mgr.deleteTestimonial(id); return ResponseEntity.ok(ApiResponse.ok(null, "Testimonial deleted"));
    }

    /* ── FAQs ── */
    @GetMapping("/faqs")
    public ResponseEntity<ApiResponse<List<Faq>>> listFaqs() {
        return ResponseEntity.ok(ApiResponse.ok(mgr.getAllFaqs()));
    }

    @PostMapping("/faqs")
    public ResponseEntity<ApiResponse<Faq>> createFaq(@Valid @RequestBody FaqRequest r) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok(mgr.createFaq(r), "FAQ created"));
    }

    @PutMapping("/faqs/{id}")
    public ResponseEntity<ApiResponse<Faq>> updateFaq(@PathVariable Long id, @RequestBody FaqRequest r) {
        return ResponseEntity.ok(ApiResponse.ok(mgr.updateFaq(id, r), "FAQ updated"));
    }

    @DeleteMapping("/faqs/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteFaq(@PathVariable Long id) {
        mgr.deleteFaq(id); return ResponseEntity.ok(ApiResponse.ok(null, "FAQ deleted"));
    }

    /* ── INQUIRIES ── */
    @GetMapping("/inquiries")
    public ResponseEntity<ApiResponse<PageResponse<Inquiry>>> listInquiries(
            @RequestParam(defaultValue="0") int page,
            @RequestParam(defaultValue="20") int size,
            @RequestParam(required=false) String status,
            @RequestParam(required=false) String q) {
        return ResponseEntity.ok(ApiResponse.ok(mgr.getInquiries(page, size, status, q)));
    }

    @PatchMapping("/inquiries/{id}/status")
    public ResponseEntity<ApiResponse<Inquiry>> updateInquiryStatus(
            @PathVariable Long id, @RequestBody InquiryStatusRequest r) {
        return ResponseEntity.ok(ApiResponse.ok(mgr.updateInquiryStatus(id, r), "Status updated"));
    }

    @DeleteMapping("/inquiries/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteInquiry(@PathVariable Long id) {
        mgr.deleteInquiry(id); return ResponseEntity.ok(ApiResponse.ok(null, "Inquiry deleted"));
    }

    /* ── BLOG ── */
    @GetMapping("/blog")
    public ResponseEntity<ApiResponse<List<BlogPost>>> listPosts() {
        return ResponseEntity.ok(ApiResponse.ok(mgr.getAllPosts()));
    }

    @PostMapping("/blog")
    public ResponseEntity<ApiResponse<BlogPost>> createPost(@Valid @RequestBody BlogRequest r) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok(mgr.createPost(r), "Post created"));
    }

    @PutMapping("/blog/{id}")
    public ResponseEntity<ApiResponse<BlogPost>> updatePost(@PathVariable Long id, @RequestBody BlogRequest r) {
        return ResponseEntity.ok(ApiResponse.ok(mgr.updatePost(id, r), "Post updated"));
    }

    @DeleteMapping("/blog/{id}")
    public ResponseEntity<ApiResponse<Void>> deletePost(@PathVariable Long id) {
        mgr.deletePost(id); return ResponseEntity.ok(ApiResponse.ok(null, "Post deleted"));
    }

    /* ── SETTINGS ── */
    @GetMapping("/settings")
    public ResponseEntity<ApiResponse<List<SiteSettings>>> listSettings() {
        return ResponseEntity.ok(ApiResponse.ok(mgr.getAllSettings()));
    }

    @PutMapping("/settings/{key}")
    public ResponseEntity<ApiResponse<SiteSettings>> upsertSetting(
            @PathVariable String key,
            @RequestBody Map<String,String> body) {
        return ResponseEntity.ok(ApiResponse.ok(
            mgr.upsertSetting(key, body.get("value"), body.get("description"), body.get("category")),
            "Setting saved"));
    }
}
