package com.example.TenantSystem.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record TenantRequest(
        @NotBlank @Pattern(regexp = "^[a-zA-Z0-9_-]{3,40}$") String tenantCode,
        @NotBlank @Size(min = 2, max = 120) String providerName,
        @NotBlank @Size(min = 2, max = 120) String pocName,
        @Email @NotBlank String pocEmail
) {
}
