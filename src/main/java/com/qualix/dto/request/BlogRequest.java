package com.qualix.dto.request;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
@Data
public class BlogRequest {
    @NotBlank
    private String title;
    private String slug;
    private String excerpt;
    private String content;
    private String category;
    private String tags;
    private String featuredImage;
    private String metaTitle;
    private String metaDescription;
    private Boolean published;
    private Boolean featured;
}
