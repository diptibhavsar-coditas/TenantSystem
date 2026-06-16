package com.example.TenantSystem.Controller;

import com.example.TenantSystem.DTO.TenantRequest;
import com.example.TenantSystem.DTO.UserRequest;
import com.example.TenantSystem.Entity.master.AppUser;
import com.example.TenantSystem.Entity.tenant.Tenant;
import com.example.TenantSystem.service.TenantService;
import com.example.TenantSystem.service.UserService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
@PreAuthorize("hasRole('MANAGEMENT')")
public class AdminController {

    private final TenantService tenantService;
    private final UserService userService;

    public AdminController(TenantService tenantService, UserService userService) {
        this.tenantService = tenantService;
        this.userService = userService;
    }

    @DeleteMapping("/delete")

    @PostMapping("/tenants")
    public Tenant createTenant(@Valid @RequestBody TenantRequest request) {
        return tenantService.create(request);
    }

    @GetMapping("/tenants")
    public List<Tenant> tenants() {
        return tenantService.list();
    }

    @PostMapping("/users")
    public AppUser createUser(@Valid @RequestBody UserRequest request) {
        return userService.create(request);
    }

    @GetMapping("/users")
    public List<AppUser> users() {
        return userService.list();
    }
}
