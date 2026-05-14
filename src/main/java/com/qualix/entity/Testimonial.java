package com.qualix.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity @Table(name = "testimonials")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Testimonial extends BaseEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 150)
    private String clientName;

    @Column(length = 150)
    private String designation;

    @Column(length = 200)
    private String company;

    @Column(length = 100)
    private String industry;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String content;

    @Builder.Default
    private Integer rating = 5;

    @Builder.Default
    private Boolean active = true;

    @Builder.Default
    private Integer displayOrder = 0;
}
