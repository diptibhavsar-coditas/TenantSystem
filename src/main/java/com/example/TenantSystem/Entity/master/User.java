package com.example.TenantSystem.Entity.master;

import com.example.TenantSystem.Enum.Role;
import com.example.TenantSystem.Entity.tenant.Tenant;
import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table( name = "users")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Setter
@Getter

public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String firstName;

    private String lastName;

    @Column(unique = true)
    private String email;
    private String password;

    private Long phoneNo;

    @Enumerated(EnumType.STRING)
    private Role userType;

    private boolean isActive;


    @ManyToMany(fetch =FetchType.EAGER)
    @JoinTable( name = "user_roles",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "role_id")
    )
    private Set<com.example.TenantSystem.Entity.master.Role> role = new HashSet<>();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tenant_id")
    private Tenant tenant;

}
