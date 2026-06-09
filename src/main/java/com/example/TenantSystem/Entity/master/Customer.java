package com.example.TenantSystem.Entity.master;


import com.example.TenantSystem.Entity.tenant.City;
import com.example.TenantSystem.Entity.tenant.District;
import com.example.TenantSystem.Entity.tenant.State;
import com.example.TenantSystem.Entity.tenant.Tenant;
import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "customers")
public class Customer extends BaseEntity {

    @Column(nullable = false,length = 60)
    private String tenantCode;

    @Column(nullable = false,length = 100)
    private String fullName;

    @Column(nullable = false,length = 50)
    private String email;

    @Column(nullable = false, length=100)
    private String addresLine;

    @Column(nullable = false, length=100)
    private String areaName;

    @Column(nullable = false, length=20)
    private String district;

    @Column(nullable = false, length=20)
    private String City;

    @Column(nullable = false, length=20)
    private String State;

    @Column(nullable = false)
    private Long pinCode;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 40)
    private MeterCategory meterCategory;


}
