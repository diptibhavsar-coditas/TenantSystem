package com.example.TenantSystem.Entity.tenant;
import com.example.TenantSystem.Entity.master.BaseEntity;
import com.example.TenantSystem.Entity.master.User;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "technician_areas")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TechnicianArea extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private User technician;

    @ManyToOne
    private City city;

    private String areaName;

    private String pincode;
}
