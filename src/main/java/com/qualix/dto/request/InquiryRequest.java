package com.qualix.dto.request;
import jakarta.validation.constraints.*;
import lombok.Data;
@Data
public class InquiryRequest {
    @NotBlank @Size(max=150)
    private String fullName;
    @NotBlank @Email @Size(max=200)
    private String email;
    @Pattern(regexp="^[+]?[0-9\\s\\-().]{7,20}$", message="Invalid phone")
    private String phone;
    @Size(max=200)
    private String companyName;
    @Size(max=200)
    private String serviceInterest;
    @NotBlank @Size(min=10, max=2000)
    private String message;
}
