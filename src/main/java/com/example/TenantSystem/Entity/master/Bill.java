package com.example.TenantSystem.Entity.master;
import com.example.TenantSystem.Enum.BillStatus;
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
@Builder
public class Bill extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Customer customer;

    @OneToOne
    private MeterReading reading;

    private String billNumber;

    private BigDecimal billAmount;

    private LocalDate dueDate;

    @Enumerated(EnumType.STRING)
    private BillStatus status;
}
