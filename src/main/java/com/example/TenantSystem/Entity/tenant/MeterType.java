package com.example.TenantSystem.Entity.tenant;

import com.example.TenantSystem.Entity.master.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "meter_types")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MeterType extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "tenant_id")
    private Tenant tenant;

    private String meterName;

    private String description;
}