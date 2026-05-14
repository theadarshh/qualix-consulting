package com.qualix.service.admin;

import com.qualix.dto.request.LoginRequest;
import com.qualix.dto.response.LoginResponse;
import com.qualix.entity.AdminUser;
import com.qualix.repository.AdminUserRepository;
import com.qualix.security.JwtUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service @RequiredArgsConstructor
public class AuthService {

    private final AdminUserRepository repo;
    private final PasswordEncoder encoder;
    private final JwtUtils jwtUtils;

    public LoginResponse login(LoginRequest req) {
        AdminUser user = repo.findByEmail(req.getEmail())
            .orElseThrow(() -> new BadCredentialsException("Invalid credentials"));
        if (!user.getActive()) throw new BadCredentialsException("Account disabled");
        if (!encoder.matches(req.getPassword(), user.getPassword()))
            throw new BadCredentialsException("Invalid credentials");
        String token = jwtUtils.generateToken(user.getEmail(), user.getRole());
        return LoginResponse.builder()
            .token(token).email(user.getEmail())
            .fullName(user.getFullName()).role(user.getRole())
            .expiresIn(86400000L).build();
    }
}
