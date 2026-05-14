package com.qualix.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity @Table(name = "services")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Service extends BaseEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 200)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(columnDefinition = "TEXT")
    private String benefits;

    @Column(columnDefinition = "TEXT")
    private String process;

    @Column(length = 100)
    private String iconClass;

    @Column(length = 100)
    private String category;

    @Column(length = 100)
    private String slug;

    @Builder.Default
    private Integer displayOrder = 0;

    @Builder.Default
    private Boolean active = true;

    @Builder.Default
    private Boolean featured = false;
}
