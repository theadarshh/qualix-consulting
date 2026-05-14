package com.qualix.controller.admin;

import com.qualix.dto.request.ChangePasswordRequest;
import com.qualix.dto.request.LoginRequest;
import com.qualix.dto.response.ApiResponse;
import com.qualix.dto.response.LoginResponse;
import com.qualix.entity.AdminUser;
import com.qualix.repository.AdminUserRepository;
import com.qualix.service.admin.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;
    private final AdminUserRepository adminRepo;
    private final PasswordEncoder encoder;

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<LoginResponse>> login(@Valid @RequestBody LoginRequest req) {
        return ResponseEntity.ok(ApiResponse.ok(authService.login(req), "Login successful"));
    }

    @PostMapping("/admin/change-password")
    public ResponseEntity<ApiResponse<Void>> changePassword(
            @Valid @RequestBody ChangePasswordRequest req) {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        AdminUser user = adminRepo.findByEmail(email)
                .orElseThrow(() -> new com.qualix.exception.ResourceNotFoundException("Admin user not found"));
        if (!encoder.matches(req.getCurrentPassword(), user.getPassword())) {
            return ResponseEntity.badRequest()
                    .body(ApiResponse.err("Current password is incorrect.", "WRONG_PASSWORD"));
        }
        user.setPassword(encoder.encode(req.getNewPassword()));
        adminRepo.save(user);
        return ResponseEntity.ok(ApiResponse.ok(null, "Password updated successfully."));
    }
}
