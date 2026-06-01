package com.example.TenantSystem.entity.master;

import jakarta.persistence.*;
import jdk.jfr.Enabled;
import lombok.Builder;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@RequiredArgsConstructor
@Builder
public class SalesPortfolio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "provider_id")
    private ElectricityProvider provider;

    @OneToOne
    private Client_Poc clientPoc;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User salesPerson;

}
