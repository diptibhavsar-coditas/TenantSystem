package com.example.TenantSystem.repository;

import com.example.TenantSystem.Entity.tenant.Portfolio;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PortfolioRepository extends JpaRepository<Portfolio ,Long> {
    List<Portfolio> findByTenantCode(String tenantCode);
   // List<Portfolio> findBySalesOwnerEmail(String salesOwnerEmail);
}
