package com.example.TenantSystem.entity.master;


import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Entity
@Table( name = "Client_POC")
@RequiredArgsConstructor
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
