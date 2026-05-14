package com.qualix.dto.request;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
@Data
public class TestimonialRequest {
    @NotBlank
    private String clientName;
    private String designation;
    private String company;
    private String industry;
    @NotBlank
    private String content;
    private Integer rating;
    private Boolean active;
    private Integer displayOrder;
}
