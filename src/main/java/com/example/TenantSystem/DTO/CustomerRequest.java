package com.example.TenantSystem.DTO;

import com.example.TenantSystem.Enum.MeterCategory;
import jakarta.validation.constraints.*;

public record CustomerRequest(
        @NotBlank @Pattern(regexp = "^[a-zA-Z0-9_-]{3,40}$") String tenantCode,
        @NotBlank @Size(min = 2, max = 120) String fullName,
        @Email @NotBlank String email,
        @NotBlank @Size(min = 5, max = 120) String addressLine,
        @NotBlank @Size(min = 2, max = 80) String stateName,
        @NotBlank @Size(min = 2, max = 80) String districtName,
        @NotBlank @Size(min = 2, max = 80) String cityName,
        @NotBlank @Pattern(regexp = "^[1-9][0-9]{5}$") String pincode,
        @NotBlank @Size(min = 2, max = 80) String areaName,
        @NotNull MeterCategory meterCategory
) {
}
