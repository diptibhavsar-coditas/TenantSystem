package com.example.TenantSystem.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table( name = "users")
@RequiredArgsConstructor
@Setter
@Getter
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long user_id;

    private String username;

    private String password;

    private String role;
}
