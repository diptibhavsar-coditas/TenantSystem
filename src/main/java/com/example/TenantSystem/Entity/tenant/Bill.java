package com.example.TenantSystem.Entity.tenant;
import com.example.TenantSystem.Entity.master.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "bills")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class Bill extends BaseEntity {

    @Column(nullable = false,length = 60)
    private String tenantCode;

    @Column(nullable = false)
    private Long CustomerId;

    @Column(nullable = false)
    private Integer unitsConsumed;

    @Column(nullable = false,precision = 10,scale = 2)
    private BigDecimal totalAmount;

    @Column(nullable = false)
    private LocalDate dueDate;

}
