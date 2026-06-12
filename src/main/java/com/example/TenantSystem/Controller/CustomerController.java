package com.example.TenantSystem.Controller;


import com.example.TenantSystem.DTO.CustomerRequest;
import com.example.TenantSystem.Entity.master.Customer;
import com.example.TenantSystem.service.PlatformService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import javax.swing.*;
import java.util.List;

@RestController
@RequestMapping("/api/customer")
public class CustomerController {

    private final PlatformService platformService;

    public CustomerController(PlatformService platformService) {
        this.platformService = platformService;
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('CRM','PROVIDER_POC','MANAGEMENT')")
    public Customer create(@Valid @RequestBody CustomerRequest request) {
        return platformService.createCustomer(request);
    }

    @GetMapping("/{tenantCode}")
    @PreAuthorize("isAuthenticated()")
    public List<Customer> list(@PathVariable @Pattern(regexp = "^[a-zA-Z0-9_-]{3,40}$") String tenantCode) {
        return platformService.customers(tenantCode);
    }
}

