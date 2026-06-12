package com.example.TenantSystem.Controller;

import com.example.TenantSystem.DTO.MeterTypeConfigRequest;
import com.example.TenantSystem.Entity.master.MeterTypeConfig;
import com.example.TenantSystem.service.PlatformService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/meter-config")
public class MeterConfigController {
    private final PlatformService platformService;

    public MeterConfigController(PlatformService platformService) {
        this.platformService = platformService;
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('PROVIDER_POC','MANAGEMENT','OPERATIONAL_HEAD')")
    public MeterTypeConfig create(@Valid @RequestBody MeterTypeConfigRequest request){
        return platformService.createMeterConfig(request);
    }

    @GetMapping("/{tenantCode}")
    public List<MeterTypeConfig> list(@PathVariable @Pattern(regexp = "^[a-zA-Z0-9_-]{3,40}$") String tenantCode){
        return platformService.meterConfigs(tenantCode);
    }
}
