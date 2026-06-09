package com.example.TenantSystem.DTO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder

public record AuthResponse(String token, String tokenType) {
}
