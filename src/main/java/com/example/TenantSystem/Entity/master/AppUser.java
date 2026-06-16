package com.example.TenantSystem.Entity.master;


import com.example.TenantSystem.Enum.Role;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.Table;
import java.util.HashSet;
import java.util.Set;


@Entity
@Table(name = "app_users")
public class AppUser extends BaseEntity {

        @Column(nullable = false, unique = true, length = 160)
        private String email;

        @Column(nullable = false)
        private String passwordHash;

        @Column(nullable = false, length = 100)
        private String fullName;

        @Column(length = 60)
        private String tenantCode;

        @ElementCollection(fetch = FetchType.EAGER)
        @Enumerated(EnumType.STRING)
        private Set<Role> roles = new HashSet<>();

        private boolean active = true;

        protected AppUser() {
        }

        public AppUser(String email, String passwordHash, String fullName, String tenantCode, Set<Role> roles) {
                this.email = email;
                this.passwordHash = passwordHash;
                this.fullName = fullName;
                this.tenantCode = tenantCode;
                this.roles = roles;
        }

        public String getEmail() {
                return email;
        }

        @JsonIgnore
        public String getPasswordHash() {
                return passwordHash;
        }

        public String getFullName() {
                return fullName;
        }

        public String getTenantCode() {
                return tenantCode;
        }

        public Set<Role> getRoles() {
                return roles;
        }

        public boolean isActive() {
                return active;
        }
}
