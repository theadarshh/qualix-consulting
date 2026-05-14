package com.qualix.dto.request;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
@Data
public class ServiceRequest {
    @NotBlank @Size(max=200)
    private String title;
    private String description;
    private String benefits;
    private String process;
    @Size(max=100)
    private String iconClass;
    @Size(max=100)
    private String category;
    @Size(max=100)
    private String slug;
    private Integer displayOrder;
    private Boolean active;
    private Boolean featured;
}
