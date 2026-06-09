package com.example.TenantSystem.DTO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
public class AuthResponse {
    private String token;
    private String tokenType ="Bearer";
    private Long userId;
    private String fullname;
    private String email;
    private String role;
}
