package com.example.TenantSystem.Entity.tenant;

import com.example.TenantSystem.Entity.master.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;

@Getter
@Entity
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

    protected ServiceLocation() {
    }

    public ServiceLocation(String tenantCode, String stateName, String districtName, String cityName, String headEmail) {
        this.tenantCode = tenantCode;
        this.stateName = stateName;
        this.districtName = districtName;
        this.cityName = cityName;
        this.headEmail = headEmail;
    }

}
