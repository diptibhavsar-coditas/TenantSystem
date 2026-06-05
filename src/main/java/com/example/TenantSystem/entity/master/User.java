package com.example.TenantSystem.entity.master;

import com.example.TenantSystem.entity.tenant.Tenant;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JoinFormula;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table( name = "users")
@RequiredArgsConstructor
@Setter
@Getter
@Builder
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
    private RoleType userType;

   // private boolean isActive;


    @ManyToMany(fetch =FetchType.EAGER)
    @JoinTable( name = "user_roles",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "role_id")
    )
    private Set<Role> roles = new HashSet<>();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tenant_id")
    private Tenant tenant;

}
