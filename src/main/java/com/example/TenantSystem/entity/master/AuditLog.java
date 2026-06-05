package com.example.TenantSystem.entity.master;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "audit_logs")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuditLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;

    private String actionType;

    private String entityName;

    private Long entityId;

    @Column(columnDefinition = "LONGTEXT")
    private String oldValue;

    @Column(columnDefinition = "LONGTEXT")
    private String newValue;

    private LocalDateTime createdAt;
}
