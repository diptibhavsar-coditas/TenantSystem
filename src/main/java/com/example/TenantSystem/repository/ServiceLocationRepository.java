package com.example.TenantSystem.repository;

import com.example.TenantSystem.Entity.tenant.ServiceLocation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ServiceLocationRepository extends JpaRepository<ServiceLocation,Long> {

    List<ServiceLocation> findByTenantCode(String tenantCode);
}
