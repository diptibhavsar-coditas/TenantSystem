package com.example.TenantSystem.Entity.master;


import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "App_users")
public class AppUser extends BaseEntity {

        @Column(nullable = false,length = 100)
        private String fullname;

        @Column(nullable = false,unique = true,length = 160)
        private String email;

        @Column(nullable = false)
        private String passwordHash;

        @Column(nullable = false)
        private String tenantCode;

        @ElementCollection(fetch = FetchType.EAGER)
        @Enumerated(EnumType.STRING)
        private Set<Role> roles =new HashSet<>();

        private boolean active=true;

}
