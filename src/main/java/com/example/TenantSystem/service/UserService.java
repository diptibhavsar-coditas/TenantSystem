package com.example.TenantSystem.service;
import com.example.TenantSystem.DTO.UserRequest;
import com.example.TenantSystem.Entity.master.AppUser;
import com.example.TenantSystem.exception.BadRequestException;
import com.example.TenantSystem.repository.AppUserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private final AppUserRepository appUserRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(AppUserRepository appUserRepository, PasswordEncoder passwordEncoder) {
        this.appUserRepository = appUserRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public AppUser create(UserRequest request) {
        if (appUserRepository.existsByEmail(request.email())) {
            throw new BadRequestException("User email already exists");
        }
        String tenantCode = request.tenantCode() == null || request.tenantCode().isBlank()
                ? null
                : request.tenantCode().toLowerCase();
        return appUserRepository.save(new AppUser(
                request.email().toLowerCase(),
                passwordEncoder.encode(request.password()),
                request.fullName(),
                tenantCode,
                request.roles()));
    }

    public List<AppUser> list() {
        return appUserRepository.findAll();

    }
}