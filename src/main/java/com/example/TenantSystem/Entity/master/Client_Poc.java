package com.example.TenantSystem.Entity.master;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Table( name = "Client_POC")
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Builder
public class Client_Poc {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne
    @JoinColumn(name = "provider_id")
    private ElectricityProvider provider;
}
