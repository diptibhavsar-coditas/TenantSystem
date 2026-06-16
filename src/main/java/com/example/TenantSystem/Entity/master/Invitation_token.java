package com.example.TenantSystem.Entity.master;


import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "invitation_token")
@Builder
public class Invitation_token {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String email ;

    @Column(unique = true)
    private String token;

    private LocalDateTime expiresAt;

    private boolean used;

}
