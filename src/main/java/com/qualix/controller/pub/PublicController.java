package com.qualix.controller.pub;

import com.qualix.dto.response.ApiResponse;
import com.qualix.entity.*;
import com.qualix.service.pub.PublicDataService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/public")
@RequiredArgsConstructor
public class PublicController {

    private final PublicDataService svc;

    @GetMapping("/services")
    public ResponseEntity<ApiResponse<List<Service>>> services() {
        return ResponseEntity.ok(ApiResponse.ok(svc.getActiveServices(), "Services fetched"));
    }

    @GetMapping("/services/{slug}")
    public ResponseEntity<ApiResponse<Service>> serviceBySlug(@PathVariable String slug) {
        return ResponseEntity.ok(ApiResponse.ok(svc.getServiceBySlug(slug)));
    }

    @GetMapping("/training")
    public ResponseEntity<ApiResponse<List<TrainingProgram>>> training() {
        return ResponseEntity.ok(ApiResponse.ok(svc.getActiveTraining()));
    }

    @GetMapping("/certifications")
    public ResponseEntity<ApiResponse<List<Certification>>> certs() {
        var certs = svc.getActiveCerts();
        return ResponseEntity.ok(ApiResponse.ok(certs));
    }

    @GetMapping("/testimonials")
    public ResponseEntity<ApiResponse<List<Testimonial>>> testimonials() {
        return ResponseEntity.ok(ApiResponse.ok(svc.getActiveTestimonials()));
    }

    @GetMapping("/faqs")
    public ResponseEntity<ApiResponse<List<Faq>>> faqs(@RequestParam(required=false) String category) {
        List<Faq> result = category != null ? svc.getFaqsByCategory(category) : svc.getActiveFaqs();
        return ResponseEntity.ok(ApiResponse.ok(result));
    }

    @GetMapping("/settings")
    public ResponseEntity<ApiResponse<Map<String,String>>> settings() {
        return ResponseEntity.ok(ApiResponse.ok(svc.getSiteSettings()));
    }
}
