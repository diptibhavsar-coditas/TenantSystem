package com.example.TenantSystem.Entity.master;
import com.example.TenantSystem.Entity.tenant.MeterType;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "customer_connections")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CustomerConnection extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Customer customer;

    @ManyToOne
    private MeterType meterType;

    private String connectionNumber;

//    @Enumerated(EnumType.STRING)
//    private ConnectionStatus status;

    private LocalDate installationDate;
}
