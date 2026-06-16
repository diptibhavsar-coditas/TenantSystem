package com.example.TenantSystem.Entity.tenant;

import com.example.TenantSystem.Entity.master.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "portfolios")
public class Portfolio extends BaseEntity {

    @Column(nullable = false, length = 60)
    private String tenantCode;

    @Column(nullable = false, length = 160)
    private String salesOwnerEmail;

    @Column(nullable = false, length = 120)
    private String providerPocName;

    @Column(nullable = false, length = 160)
    private String providerPocEmail;

    protected Portfolio() {
    }

    public Portfolio(String tenantCode, String salesOwnerEmail, String providerPocName, String providerPocEmail) {
        this.tenantCode = tenantCode;
        this.salesOwnerEmail = salesOwnerEmail;
        this.providerPocName = providerPocName;
        this.providerPocEmail = providerPocEmail;
    }
}