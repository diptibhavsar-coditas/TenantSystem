package com.example.TenantSystem.Controller;


import com.example.TenantSystem.DTO.PortfolioRequest;
import com.example.TenantSystem.Entity.tenant.Portfolio;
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
@RequestMapping("/api/portfolios")
public class PortfolioController {

    private final PlatformService platformService;

    public PortfolioController(PlatformService platformService) {
        this.platformService = platformService;
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('MANAGEMENT','SALES')")
    public Portfolio create(@Valid @RequestBody PortfolioRequest request) {
        return platformService.createPortfolio(request);
    }

    @GetMapping("/{tenantCode}")
    @PreAuthorize("hasAnyRole('MANAGEMENT','SALES','PROVIDER_POC')")
    public List<Portfolio> list(@PathVariable @Pattern(regexp = "^[a-zA-Z0-9_-]{3,40}$") String tenantCode) {
        return platformService.portfolios(tenantCode);
    }
}