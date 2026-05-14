package com.qualix.dto.request;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
@Data
public class FaqRequest {
    @NotBlank
    private String question;
    @NotBlank
    private String answer;
    private String category;
    private Integer displayOrder;
    private Boolean active;
}
