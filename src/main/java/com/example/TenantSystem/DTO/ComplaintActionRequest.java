package com.example.TenantSystem.DTO;

import com.example.TenantSystem.Enum.ComplaintStatus;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;

public record ComplaintActionRequest (
        @Email String technicianEmail,
        @NotNull ComplaintStatus status
) {
}