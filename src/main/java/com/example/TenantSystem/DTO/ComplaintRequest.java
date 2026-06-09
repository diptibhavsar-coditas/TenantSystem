package com.example.TenantSystem.DTO;

import jakarta.validation.constraints.*;

public record ComplaintRequest(
        @NotBlank @Pattern(regexp = "^[a-zA-Z0-9_-]{3,40}$") String tenantCode,
        @NotNull @Min(1) Long customerId,
        @NotBlank @Size(min = 10, max = 500) String issueDescription
) {
}
