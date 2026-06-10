package com.example.TenantSystem.DTO;

import com.example.TenantSystem.Enum.MeterCategory;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record MeterTypeConfigRequest(
        @NotBlank @Pattern(regexp = "^[a-zA-Z0-9_-]{3,40}$") String tenantCode,
        @NotNull MeterCategory category,
        @NotNull @DecimalMin("0.01") BigDecimal ratePerUnit,
        @Min(1) @Max(30) int requiredPhotoCount,
        @Min(5) @Max(3600) int photoIntervalSeconds
) {
}
