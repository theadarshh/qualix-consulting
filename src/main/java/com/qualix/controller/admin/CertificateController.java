package com.qualix.controller.admin;

import com.qualix.dto.response.ApiResponse;
import com.qualix.entity.Certificate;
import com.qualix.service.admin.CertificateService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequiredArgsConstructor
public class CertificateController {

    private final CertificateService svc;

    /** PUBLIC — frontend reads active certificates */
    @GetMapping("/api/v1/public/certificates")
    public ResponseEntity<ApiResponse<List<Certificate>>> publicList() {
        return ResponseEntity.ok(ApiResponse.ok(svc.getActive()));
    }

    /** ADMIN — full list */
    @GetMapping("/api/v1/admin/certificates")
    public ResponseEntity<ApiResponse<List<Certificate>>> adminList() {
        return ResponseEntity.ok(ApiResponse.ok(svc.getAll()));
    }

    /** ADMIN — create with optional file upload */
    @PostMapping("/api/v1/admin/certificates")
    public ResponseEntity<ApiResponse<Certificate>> create(
            @RequestParam("title")                        String title,
            @RequestParam(value = "description",  required = false) String description,
            @RequestParam(value = "displayOrder", required = false) Integer displayOrder,
            @RequestParam(value = "active",       required = false, defaultValue = "true") Boolean active,
            @RequestParam(value = "file",         required = false) MultipartFile file) throws IOException {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.ok(svc.create(title, description, displayOrder, active, file), "Certificate created"));
    }

    /** ADMIN — update (file optional) */
    @PutMapping("/api/v1/admin/certificates/{id}")
    public ResponseEntity<ApiResponse<Certificate>> update(
            @PathVariable Long id,
            @RequestParam(value = "title",        required = false) String title,
            @RequestParam(value = "description",  required = false) String description,
            @RequestParam(value = "displayOrder", required = false) Integer displayOrder,
            @RequestParam(value = "active",       required = false) Boolean active,
            @RequestParam(value = "file",         required = false) MultipartFile file) throws IOException {
        return ResponseEntity.ok(ApiResponse.ok(svc.update(id, title, description, displayOrder, active, file), "Certificate updated"));
    }

    /** ADMIN — delete */
    @DeleteMapping("/api/v1/admin/certificates/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        svc.delete(id);
        return ResponseEntity.ok(ApiResponse.ok(null, "Certificate deleted"));
    }
}
