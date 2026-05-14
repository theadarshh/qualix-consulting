package com.qualix.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity @Table(name = "inquiries")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Inquiry extends BaseEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 150)
    private String fullName;

    @Column(nullable = false, length = 200)
    private String email;

    @Column(length = 20)
    private String phone;

    @Column(length = 200)
    private String companyName;

    @Column(length = 200)
    private String serviceInterest;

    @Column(columnDefinition = "TEXT")
    private String message;

    @Enumerated(EnumType.STRING)
    @Builder.Default
    private InquiryStatus status = InquiryStatus.NEW;

    @Column(length = 50)
    private String ipAddress;

    @Column(columnDefinition = "TEXT")
    private String adminNotes;

    public enum InquiryStatus { NEW, IN_PROGRESS, RESPONDED, CLOSED }
}
