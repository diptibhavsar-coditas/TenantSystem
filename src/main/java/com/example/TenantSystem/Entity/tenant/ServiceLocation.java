package com.example.TenantSystem.Entity.tenant;

import com.example.TenantSystem.Entity.master.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "service_locations")
public class ServiceLocation extends BaseEntity {

    @Column(nullable = false, length = 60)
    private String tenantCode;

    @Column(nullable = false, length = 80)
    private String stateName;

    @Column(nullable = false, length = 80)
    private String districtName;

    @Column(nullable = false, length = 80)
    private String cityName;

    @Column(nullable = false, length = 160)
    private String headEmail;

}