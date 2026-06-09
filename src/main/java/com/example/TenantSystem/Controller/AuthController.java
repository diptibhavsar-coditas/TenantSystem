package com.example.TenantSystem.Controller;

import com.example.TenantSystem.DTO.AuthRequest;
import com.example.TenantSystem.DTO.AuthResponse;
import com.example.TenantSystem.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

        @Autowired
        private final AuthService authService;

        @PostMapping("/login")
        public ResponseEntity<AuthResponse> register(
                @Valid @RequestBody AuthRequest.Register request) {

            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(authService.register(request));
        }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(
            @Valid @RequestBody AuthRequest.Login request) {

        return ResponseEntity.ok(authService.login(request));
    }

}
