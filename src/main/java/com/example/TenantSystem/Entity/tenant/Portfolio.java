package com.example.TenantSystem.Entity.tenant;

import com.example.TenantSystem.Entity.master.BaseEntity;
import com.example.TenantSystem.Entity.master.User;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "portfolios")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Portfolio extends BaseEntity {

    @Column(nullable = false, length = 60)
    private String tenantCode;

    @Column(nullable = false, length = 160)
    private String salesOwnerEmail;

    @Column(nullable = false, length = 120)
    private String providerPocName;

    @Column(nullable = false, length = 160)
    private String providerPocEmail;
}