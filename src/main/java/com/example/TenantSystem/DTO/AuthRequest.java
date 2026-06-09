package com.example.TenantSystem.DTO;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

public record AuthRequest(
        @Email @NotBlank String email,
        @NotBlank @Size(min = 6, max = 80) String password
) {
}