package com.example.TenantSystem.Entity.master;


import com.example.TenantSystem.Enum.Role;
import jakarta.persistence.*;
import lombok.*;
import org.jspecify.annotations.Nullable;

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

        public <E> AppUser(String mail, @Nullable String encode, String coditasAdmin, Object o, Set<E> management) {
        }
}
