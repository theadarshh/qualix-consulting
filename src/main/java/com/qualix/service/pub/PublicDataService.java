package com.qualix.service.pub;

import com.qualix.entity.*;
import com.qualix.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service @RequiredArgsConstructor
@Transactional(readOnly = true)
public class PublicDataService {

    private final ServiceRepository serviceRepo;
    private final TrainingProgramRepository trainingRepo;
    private final CertificationRepository certRepo;
    private final TestimonialRepository testiRepo;
    private final FaqRepository faqRepo;
    private final BlogPostRepository blogRepo;
    private final SiteSettingsRepository settingsRepo;

    public List<com.qualix.entity.Service> getActiveServices() {
        return serviceRepo.findByActiveTrueOrderByDisplayOrderAsc();
    }

    public com.qualix.entity.Service getServiceBySlug(String slug) {
        return serviceRepo.findBySlug(slug)
            .orElseThrow(() -> new com.qualix.exception.ResourceNotFoundException("Service", "slug", slug));
    }

    public List<com.qualix.entity.Service> getServicesByCategory(String cat) {
        return serviceRepo.findByCategoryAndActiveTrueOrderByDisplayOrderAsc(cat);
    }

    public List<TrainingProgram> getActiveTraining() {
        return trainingRepo.findByActiveTrueOrderByDisplayOrderAsc();
    }

    public List<Certification> getActiveCerts() {
        return certRepo.findByActiveTrueOrderByDisplayOrderAsc();
    }

    public List<Testimonial> getActiveTestimonials() {
        return testiRepo.findByActiveTrueOrderByDisplayOrderAsc();
    }

    public List<Faq> getActiveFaqs() {
        return faqRepo.findByActiveTrueOrderByDisplayOrderAsc();
    }

    public List<Faq> getFaqsByCategory(String cat) {
        return faqRepo.findByCategoryAndActiveTrueOrderByDisplayOrderAsc(cat);
    }

    public Map<String, String> getSiteSettings() {
        return settingsRepo.findAll().stream()
            .collect(Collectors.toMap(SiteSettings::getSettingKey, s ->
                s.getSettingValue() == null ? "" : s.getSettingValue()));
    }

    // Map certification benefits string → List
    public List<String> parseBenefits(String raw) {
        if (raw == null || raw.isBlank()) return List.of();
        return Arrays.stream(raw.split(",")).map(String::trim)
               .filter(s -> !s.isEmpty()).collect(Collectors.toList());
    }
}
