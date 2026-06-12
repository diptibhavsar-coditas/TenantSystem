package com.example.TenantSystem.Entity.master;


import com.example.TenantSystem.Enum.InvitationStatus;
import com.example.TenantSystem.Enum.Role;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Table(name = "invitations")
public class Invitation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String invitedEmail;

    //UUID token sent inside the invite link
    @Column(nullable = false, unique = true)
    private String token;

    //Role of the invitee
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role intendedRole;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private InvitationStatus status = InvitationStatus.PENDING;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role invitedBY;

    @Column(nullable = false)
    private LocalDateTime expiresAt;

    @Column(nullable = false)
    private LocalDateTime createdAt;
}
