package com.example.TenantSystem.Controller;

import com.example.TenantSystem.DTO.PortfolioRequest;
import com.example.TenantSystem.Entity.tenant.Portfolio;
import com.example.TenantSystem.service.PlatformService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/portfolio")
public class PortfoliosController {

    private final PlatformService platformService;

    public PortfoliosController(PlatformService platformService) {
        this.platformService = platformService;
    }


    @GetMapping("/{tenantCode}")
    @PreAuthorize("hasAnyRole('MANAGEMENT','SALES','PROVIDER_POC)")
    public List<Portfolio> list(@PathVariable @Pattern(regexp = "^[a-zA-Z0-9_-]{3,40}$") String tenantCode){
        return platformService.portfolios(tenantCode);
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('MANAGEMENT','SALES')")
    public Portfolio create(@Valid @RequestBody PortfolioRequest request){
        return platformService.createPortfolio(request);
    }
}
