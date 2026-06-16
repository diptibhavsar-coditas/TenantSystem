package com.example.TenantSystem.Entity.master;

import com.example.TenantSystem.Enum.MeterCategory;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import lombok.Getter;

import java.math.BigDecimal;

@Getter
@Entity
@Table(name = "meter_type_configs")
public class MeterTypeConfig extends BaseEntity {

    @Column(nullable = false, length = 60)
    private String tenantCode;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 40)
    private MeterCategory category;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal ratePerUnit;

    @Column(nullable = false)
    private int requiredPhotoCount;

    @Column(nullable = false)
    private int photoIntervalSeconds;

    protected MeterTypeConfig() {
    }

    public MeterTypeConfig(String tenantCode, MeterCategory category, BigDecimal ratePerUnit, int requiredPhotoCount, int photoIntervalSeconds) {
        this.tenantCode = tenantCode;
        this.category = category;
        this.ratePerUnit = ratePerUnit;
        this.requiredPhotoCount = requiredPhotoCount;
        this.photoIntervalSeconds = photoIntervalSeconds;
    }

}
