package com.example.TenantSystem.repository;


import java.util.List;

import com.example.TenantSystem.Entity.tenant.Complaint;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ComplaintRepository extends JpaRepository<Complaint, Long> {
    List<Complaint> findByTenantCode(String tenantCode);
    List<Complaint> findByTenantCodeAndCustomerId(String tenantCode, Long customerId);
}