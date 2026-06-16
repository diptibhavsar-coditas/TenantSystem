package com.example.TenantSystem.DTO;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import java.time.LocalDate;

public record BillRequest(
        @NotBlank @Pattern(regexp = "^[a-zA-Z0-9_-]{3,40}$") String tenantCode,
        @NotNull @Min(1) Long customerId,
        @Min(1) int unitsConsumed,
        @NotNull @FutureOrPresent LocalDate dueDate
) {
}