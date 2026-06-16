package com.example.TenantSystem.DTO;


import com.example.TenantSystem.Enum.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.util.Set;

public record UserRequest(
        @Email @NotBlank String email,
        @NotBlank @Size(min = 6, max = 80) String password,
        @NotBlank @Size(min = 2, max = 100) String fullName,
        @Pattern(regexp = "^$|^[a-zA-Z0-9_-]{3,40}$") String tenantCode,
        @NotEmpty Set<Role> roles
) {
}
