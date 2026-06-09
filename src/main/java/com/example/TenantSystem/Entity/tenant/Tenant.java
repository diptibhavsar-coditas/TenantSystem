package com.example.TenantSystem.Entity.tenant;


import com.example.TenantSystem.Enum.TenantStatus;
import com.example.TenantSystem.Entity.master.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "tenants")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Tenant  extends BaseEntity {

    @Column(nullable = false, unique = true, length = 60)
    private String tenantCode;

    @Column(nullable = false, length = 120)
    private String providerName;

    @Column(nullable = false, length = 120)
    private String pocName;

    @Column(nullable = false, length = 160)
    private String pocEmail;

    private boolean active = true;
}
