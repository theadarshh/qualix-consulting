package com.qualix.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity @Table(name = "site_settings")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class SiteSettings extends BaseEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false, length = 100)
    private String settingKey;

    @Column(columnDefinition = "TEXT")
    private String settingValue;

    @Column(length = 200)
    private String description;

    @Column(length = 50)
    @Builder.Default
    private String category = "general";
}
