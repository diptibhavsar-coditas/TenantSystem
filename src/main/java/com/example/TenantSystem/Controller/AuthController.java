package com.example.TenantSystem.Controller;

import com.example.TenantSystem.DTO.AuthRequest;
import com.example.TenantSystem.DTO.AuthResponse;
import com.example.TenantSystem.Entity.master.AppUser;
import com.example.TenantSystem.repository.AppUserRepository;
import com.example.TenantSystem.security.JwtService;
import jakarta.validation.Valid;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class    AuthController {

    private final AuthenticationManager authenticationManager;
    private final AppUserRepository appUserRepository;
    private final JwtService jwtService;

    public AuthController(AuthenticationManager authenticationManager, AppUserRepository appUserRepository, JwtService jwtService) {
        this.authenticationManager = authenticationManager;
        this.appUserRepository = appUserRepository;
        this.jwtService = jwtService;
    }

    @PostMapping("/login")
    public AuthResponse login(@Valid @RequestBody AuthRequest request) {
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.email().toLowerCase(), request.password()));
        AppUser user = appUserRepository.findByEmail(request.email().toLowerCase()).orElseThrow();
        return new AuthResponse(jwtService.createToken(user), "Bearer");
    }
}
