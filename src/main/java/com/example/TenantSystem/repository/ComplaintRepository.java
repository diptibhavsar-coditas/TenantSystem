package com.example.TenantSystem.repository;

import com.example.TenantSystem.Entity.tenant.Complaints;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ComplaintRepository extends JpaRepository<Complaints,Long> {
    List<Complaints> findByTenantCode(String tenantCode);
    List<Complaints> findByTenantCodeAndCustomerId(String tenantCode, Long customerId);
}
