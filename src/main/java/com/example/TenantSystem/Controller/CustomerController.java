package com.example.TenantSystem.Controller;

import com.example.TenantSystem.DTO.CustomerRequest;
import com.example.TenantSystem.Entity.master.Customer;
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
@RequestMapping("/api/customers")
public class CustomerController {

    private final PlatformService platformService;

    public CustomerController(PlatformService platformService) {
        this.platformService = platformService;
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('CRM','MANAGEMENT','PROVIDER_POC')")
    public Customer create(@Valid @RequestBody CustomerRequest request) {
        return platformService.createCustomer(request);
    }

    @GetMapping("/{tenantCode}")
    @PreAuthorize("isAuthenticated()")
    public List<Customer> list(@PathVariable @Pattern(regexp = "^[a-zA-Z0-9_-]{3,40}$") String tenantCode) {
        return platformService.customers(tenantCode);
    }
}
