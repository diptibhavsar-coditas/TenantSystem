package com.example.TenantSystem.Controller;

import com.example.TenantSystem.DTO.MeterTypeConfigRequest;
import com.example.TenantSystem.Entity.master.MeterTypeConfig;
import com.example.TenantSystem.service.PlatformService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;
import java.util.List;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Validated
@RestController
@RequestMapping("/api/meter-configs")
public class MeterConfigController {

    private final PlatformService platformService;

    public MeterConfigController(PlatformService platformService) {
        this.platformService = platformService;
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('PROVIDER_POC','OPERATIONAL_HEAD','MANAGEMENT')")
    public MeterTypeConfig create(@Valid @RequestBody MeterTypeConfigRequest request) {
        return platformService.createMeterConfig(request);
    }

    @GetMapping("/{tenantCode}")
    @PreAuthorize("isAuthenticated()")
    public List<MeterTypeConfig> list(@PathVariable @Pattern(regexp = "^[a-zA-Z0-9_-]{3,40}$") String tenantCode) {
        return platformService.meterConfigs(tenantCode);
    }
}
