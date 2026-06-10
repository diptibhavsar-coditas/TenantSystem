package com.example.TenantSystem.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record PortfolioRequest(
        @NotBlank @Pattern(regexp = "^[a-zA-Z0-9_-]{3,40}$") String tenantCode,
        @Email @NotBlank String salesOwnerEmail,
        @NotBlank @Size(min = 2, max = 120) String providerPocName,
        @Email @NotBlank String providerPocEmail
) {
}
