package com.example.TenantSystem.Controller;


import com.example.TenantSystem.DTO.ComplaintActionRequest;
import com.example.TenantSystem.DTO.ComplaintRequest;
import com.example.TenantSystem.Entity.tenant.Complaints;
import com.example.TenantSystem.service.PlatformService;
import jakarta.persistence.PrePersist;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Validated
@RequestMapping("/api/complaints")
public class ComplaintController {

    private final PlatformService platformService;

    public ComplaintController(PlatformService platformService){
        this.platformService= platformService;
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('CUSTOMER','BPO_PERSONNEL','MANAGEMENT')")
    public Complaints create(@Valid @RequestBody ComplaintRequest request) {
        return platformService.createComplaint(request);
    }

    @PatchMapping("/{id}")
    @PreAuthorize("hasAnyRole('BPO_PERSONNEL','BPO_MANAGER','BPO_HIGHER_MANAGER','TECHNICIAN','MANAGEMENT')")
    public Complaints update(@PathVariable Long id, @Valid @RequestBody ComplaintActionRequest request) {
        return platformService.updateComplaint(id, request);
    }

    @GetMapping("/{tenantCode}")
    @PreAuthorize("isAuthenticated()")
    public List<Complaints> list(@PathVariable @Pattern(regexp = "^[a-zA-Z0-9_-]{3,40}$") String tenantCode) {
        return platformService.complaints(tenantCode);
    }
}
