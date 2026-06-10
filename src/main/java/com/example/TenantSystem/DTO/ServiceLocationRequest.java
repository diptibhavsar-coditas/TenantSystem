package com.example.TenantSystem.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record ServiceLocationRequest(
        @NotBlank @Pattern(regexp = "^[a-zA-Z0-9_-]{3,40}$") String tenantCode,
        @NotBlank @Size(min = 2, max = 80) String stateName,
        @NotBlank @Size(min = 2, max = 80) String districtName,
        @NotBlank @Size(min = 2, max = 80) String cityName,
        @Email @NotBlank String headEmail
) {
}
