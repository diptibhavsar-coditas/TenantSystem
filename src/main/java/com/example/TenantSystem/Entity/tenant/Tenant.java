package com.example.TenantSystem.Entity.tenant;


import com.example.TenantSystem.Enum.TenantStatus;
import com.example.TenantSystem.Entity.master.BaseEntity;
import com.example.TenantSystem.Entity.master.User;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "tenants")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Tenant  extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String companyName;

    @Column(unique = true)
    private String companyCode;

    private String email;

    private String phone;

    private String address;

    @Enumerated(EnumType.STRING)
    private TenantStatus status;

    @OneToMany(mappedBy = "tenant")
    private List<User> users = new ArrayList<>();
}
