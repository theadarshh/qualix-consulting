package com.qualix.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "certificates")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Certificate extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 200)
    private String title;

    @Column(length = 500)
    private String description;

    /** Relative path stored as served: /uploads/certificates/filename.ext */
    @Column(length = 500)
    private String filePath;

    /** "image" or "pdf" */
    @Column(length = 10)
    private String fileType;

    /** original filename for display */
    @Column(length = 200)
    private String originalFileName;

    @Builder.Default
    private Boolean active = true;

    @Builder.Default
    private Integer displayOrder = 0;
}
