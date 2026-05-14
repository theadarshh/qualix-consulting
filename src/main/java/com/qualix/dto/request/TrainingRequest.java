package com.qualix.dto.request;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import java.math.BigDecimal;
@Data
public class TrainingRequest {
    @NotBlank
    private String title;
    private String description;
    private String duration;
    private String mode;
    private String targetAudience;
    private BigDecimal price;
    private String currency;
    private String iconClass;
    private Boolean active;
    private Integer displayOrder;
    private Boolean showPrice;
}
