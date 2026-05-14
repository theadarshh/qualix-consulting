package com.qualix.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity @Table(name = "blog_posts")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class BlogPost extends BaseEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 300)
    private String title;

    @Column(unique = true, nullable = false, length = 300)
    private String slug;

    @Column(columnDefinition = "TEXT")
    private String excerpt;

    @Column(columnDefinition = "TEXT")
    private String content;

    @Column(length = 100)
    private String category;

    @Column(length = 500)
    private String tags;

    @Column(length = 500)
    private String featuredImage;

    @Column(length = 300)
    private String metaTitle;

    @Column(length = 500)
    private String metaDescription;

    @Builder.Default
    private Boolean published = false;

    @Builder.Default
    private Boolean featured = false;

    @Builder.Default
    private Integer viewCount = 0;
}
