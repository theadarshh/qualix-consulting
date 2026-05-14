package com.qualix.service.pub;

import com.qualix.dto.request.InquiryRequest;
import com.qualix.entity.Inquiry;
import com.qualix.repository.InquiryRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service @RequiredArgsConstructor @Slf4j
public class InquiryService {

    private final InquiryRepository repo;

    @Transactional
    public Inquiry submit(InquiryRequest req, String ip) {
        Inquiry i = Inquiry.builder()
            .fullName(req.getFullName().trim())
            .email(req.getEmail().trim().toLowerCase())
            .phone(req.getPhone() != null ? req.getPhone().trim() : null)
            .companyName(req.getCompanyName() != null ? req.getCompanyName().trim() : null)
            .serviceInterest(req.getServiceInterest())
            .message(req.getMessage().trim())
            .ipAddress(ip)
            .build();
        Inquiry saved = repo.save(i);
        log.info("Inquiry #{} received from {}", saved.getId(), saved.getEmail());
        return saved;
    }
}
