package com.example.TenantSystem.Entity.tenant;

import com.example.TenantSystem.Entity.master.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "tenants")
public class Tenant extends BaseEntity {

    @Column(nullable = false, unique = true, length = 60)
    private String tenantCode;

    @Column(nullable = false, length = 120)
    private String providerName;

    @Column(nullable = false, length = 120)
    private String pocName;

    @Column(nullable = false, length = 160)
    private String pocEmail;

    private boolean active = true;

    protected Tenant() {
    }

    public Tenant(String tenantCode, String providerName, String pocName, String pocEmail) {
        this.tenantCode = tenantCode;
        this.providerName = providerName;
        this.pocName = pocName;
        this.pocEmail = pocEmail;
    }

    public String getTenantCode() {
        return tenantCode;
    }

    public String getProviderName() {
        return providerName;
    }

    public String getPocName() {
        return pocName;
    }

    public String getPocEmail() {
        return pocEmail;
    }

    public boolean isActive() {
        return active;
    }
}
