package com.example.TenantSystem.entity.master;


import com.example.TenantSystem.entity.tenant.Tenant;
import jakarta.persistence.*;
import lombok.*;
import org.modelmapper.internal.bytebuddy.implementation.bind.MethodDelegationBinder;

import javax.crypto.Cipher;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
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
