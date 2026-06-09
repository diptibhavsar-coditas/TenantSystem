package com.example.TenantSystem.Entity.master;

import com.example.TenantSystem.Enum.MeterCategory;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "meter_type_config")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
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
}