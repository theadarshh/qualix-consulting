package com.qualix.dto.response;
import lombok.*;
@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class DashboardStats {
    private long totalInquiries;
    private long newInquiries;
    private long totalServices;
    private long totalTraining;
    private long totalTestimonials;
    private long totalBlogPosts;
    private long publishedPosts;
}
