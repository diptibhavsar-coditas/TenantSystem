package com.example.TenantSystem.Entity.tenant;
import com.example.TenantSystem.Entity.master.BaseEntity;
import com.example.TenantSystem.Entity.master.User;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "state_head_assignments")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StateHeadAssignment extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private State state;

    @ManyToOne
    private User stateHead;
}