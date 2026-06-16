package com.example.TenantSystem.DTO;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record ComplaintRequest(
        @NotBlank @Pattern(regexp = "^[a-zA-Z0-9_-]{3,40}$") String tenantCode,
        @NotNull @Min(1) Long customerId,
        @NotBlank @Size(min = 10, max = 500) String issueDescription
) {
}
