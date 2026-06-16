package com.example.TenantSystem.config;

import java.util.Set;

import com.example.TenantSystem.Entity.master.AppUser;
import com.example.TenantSystem.Enum.Role;
import com.example.TenantSystem.repository.AppUserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner seedAdmin(AppUserRepository appUserRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            if (!appUserRepository.existsByEmail("admin@coditas.com")) {
                appUserRepository.save(new AppUser(
                        "admin@coditas.com",
                        passwordEncoder.encode("Admin@123"),
                        "Coditas Admin",
                        null,
                        Set.of(Role.MANAGEMENT)));
            }
        };
    }
}
