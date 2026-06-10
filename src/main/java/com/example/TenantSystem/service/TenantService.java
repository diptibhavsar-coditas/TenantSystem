package com.example.TenantSystem.service;
import com.example.TenantSystem.DTO.TenantRequest;
import com.example.TenantSystem.Entity.tenant.Tenant;
import com.example.TenantSystem.exception.BadRequestException;
import com.example.TenantSystem.repository.TenantRepository;
import com.example.TenantSystem.tenant.TenantSchemaService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TenantService {

    private final TenantRepository tenantRepository;
    private final TenantSchemaService tenantSchemaService;

    public TenantService(TenantRepository tenantRepository, TenantSchemaService tenantSchemaService) {
        this.tenantRepository = tenantRepository;
        this.tenantSchemaService = tenantSchemaService;
    }

    public Tenant create(TenantRequest request) {
        String code = request.tenantCode().toLowerCase();
        if (tenantRepository.existsByTenantCode(code)) {
            throw new BadRequestException("Tenant already exists");
        }
        Tenant tenant = tenantRepository.save(new Tenant(code, request.providerName(), request.pocName(), request.pocEmail()));
        tenantSchemaService.ensureTenantSchema(code);
        return tenant;
    }

    public List<Tenant> list() {
        return tenantRepository.findAll();
    }
}
