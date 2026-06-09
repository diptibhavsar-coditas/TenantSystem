package com.example.TenantSystem.repository;

import com.example.TenantSystem.Entity.tenant.Bill;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BillRepository extends JpaRepository<Bill,Long> {

    List<Bill> findByTenantCode(String tenantCode);
    List<Bill> findByTenantCodeAndCustomerId(String tenantCode, Long customerId);
}
