package com.example.TenantSystem.Entity.master;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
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
