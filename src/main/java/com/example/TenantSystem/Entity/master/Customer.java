package com.example.TenantSystem.Entity.master;


import com.example.TenantSystem.Entity.tenant.City;
import com.example.TenantSystem.Entity.tenant.District;
import com.example.TenantSystem.Entity.tenant.State;
import com.example.TenantSystem.Entity.tenant.Tenant;
import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "customers")
public class Customer extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name ;

    private String email;

    private Long mobile ;

    private String address;

    private Long pincode;

    @ManyToOne
    @JoinColumn(name = "tenant_id")
    private Tenant tenant;

    @ManyToOne
    private District district;

    @ManyToOne
    private City city;

    @ManyToOne
    private State state;


}
