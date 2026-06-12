package com.example.TenantSystem.repository;

import com.example.TenantSystem.Entity.master.MeterTypeConfig;
import com.example.TenantSystem.Enum.MeterCategory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface MeterTypeConfigRepository extends JpaRepository<MeterTypeConfig, Long> {

    List<MeterTypeConfig> findByTenantCode(String tenantCode);
    Optional<MeterTypeConfig> findByTenantCodeAndCategory(String tenantCode, MeterCategory category);
}
