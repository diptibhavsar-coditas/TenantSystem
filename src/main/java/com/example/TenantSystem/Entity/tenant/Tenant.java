package com.example.TenantSystem.Entity.tenant;
import com.example.TenantSystem.Entity.master.BaseEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Entity
@Table(name = "tenants")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Tenant  extends BaseEntity {

    @Column(nullable = false, unique = true, length = 60)
    private String tenantCode;

    @Column(nullable = false, length = 120)
    private String providerName;

    @Column(nullable = false, length = 120)
    private String pocName;

    @Column(nullable = false, length = 160)
    private String pocEmail;

    private boolean active = true;

    public Tenant(String code, @NotBlank @Size(min = 2, max = 120) String s, @NotBlank @Size(min = 2, max = 120) String s1, @Email @NotBlank String s2) {
    }
}
