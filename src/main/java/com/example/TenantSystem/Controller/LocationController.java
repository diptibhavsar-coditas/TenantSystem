package com.example.TenantSystem.Controller;


import com.example.TenantSystem.DTO.ServiceLocationRequest;
import com.example.TenantSystem.Entity.tenant.ServiceLocation;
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
@RequestMapping("/api/locations")
public class LocationController {

    private final PlatformService platformService;

    public LocationController(PlatformService platformService) {
        this.platformService = platformService;
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('MANAGEMENT','STATE_HEAD','DISTRICT_HEAD')")
    public ServiceLocation create(@Valid @RequestBody ServiceLocationRequest request) {
        return platformService.createLocation(request);
    }

    @GetMapping("/{tenantCode}")
    @PreAuthorize("isAuthenticated()")
    public List<ServiceLocation> list(@PathVariable @Pattern(regexp = "^[a-zA-Z0-9_-]{3,40}$") String tenantCode) {
        return platformService.locations(tenantCode);
    }
}
