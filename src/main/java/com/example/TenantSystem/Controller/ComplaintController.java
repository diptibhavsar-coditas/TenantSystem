package com.example.TenantSystem.Controller;

import com.example.TenantSystem.DTO.ComplaintActionRequest;
import com.example.TenantSystem.DTO.ComplaintRequest;
import com.example.TenantSystem.Entity.tenant.Complaint;
import com.example.TenantSystem.service.PlatformService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;
import java.util.List;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Validated
@RestController
@RequestMapping("/api/complaints")
public class ComplaintController {

    private final PlatformService platformService;

    public ComplaintController(PlatformService platformService) {
        this.platformService = platformService;
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('CUSTOMER','BPO_PERSONNEL','MANAGEMENT')")
    public Complaint create(@Valid @RequestBody ComplaintRequest request) {
        return platformService.createComplaint(request);
    }

    @PatchMapping("/{id}")
    @PreAuthorize("hasAnyRole('BPO_PERSONNEL','BPO_MANAGER','BPO_HIGHER_MANAGER','TECHNICIAN','MANAGEMENT')")
    public Complaint update(@PathVariable Long id, @Valid @RequestBody ComplaintActionRequest request) {
        return platformService.updateComplaint(id, request);
    }

    @GetMapping("/{tenantCode}")
    @PreAuthorize("isAuthenticated()")
    public List<Complaint> list(@PathVariable @Pattern(regexp = "^[a-zA-Z0-9_-]{3,40}$") String tenantCode) {
        return platformService.complaints(tenantCode);
    }
}
