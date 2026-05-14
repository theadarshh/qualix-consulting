package com.qualix.controller.pub;

import com.qualix.dto.request.InquiryRequest;
import com.qualix.dto.response.ApiResponse;
import com.qualix.entity.Inquiry;
import com.qualix.service.pub.InquiryService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/public/inquiries")
@RequiredArgsConstructor
public class InquiryController {

    private final InquiryService svc;

    @PostMapping
    public ResponseEntity<ApiResponse<Inquiry>> submit(
            @Valid @RequestBody InquiryRequest req,
            HttpServletRequest httpReq) {
        String ip = getIp(httpReq);
        Inquiry saved = svc.submit(req, ip);
        return ResponseEntity.status(HttpStatus.CREATED).body(
            ApiResponse.ok(saved, "Thank you! Our team will contact you within 24 hours."));
    }

    private String getIp(HttpServletRequest req) {
        String xff = req.getHeader("X-Forwarded-For");
        return xff != null ? xff.split(",")[0].trim() : req.getRemoteAddr();
    }
}
