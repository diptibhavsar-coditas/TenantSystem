package com.example.TenantSystem.Entity.master;

import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;


@MappedSuperclass
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public abstract class BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id ;

    private Instant createdAt = Instant.now();
}