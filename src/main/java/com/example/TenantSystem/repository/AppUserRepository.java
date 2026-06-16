package com.example.TenantSystem.repository;

import java.util.Optional;

import com.example.TenantSystem.Entity.master.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppUserRepository extends JpaRepository<AppUser, Long> {
    Optional<AppUser> findByEmail(String email);
    boolean existsByEmail(String email);
}
