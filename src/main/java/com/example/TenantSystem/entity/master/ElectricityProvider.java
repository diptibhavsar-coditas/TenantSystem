package com.example.TenantSystem.entity.master;


import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Entity
@RequiredArgsConstructor
@Builder
@Getter
@Setter
@Table(name = "Electricity_Provider")
public class ElectricityProvider {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String providerName;
    private String logo;
    private boolean active;

}
