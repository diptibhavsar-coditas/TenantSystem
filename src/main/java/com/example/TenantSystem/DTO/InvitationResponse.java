package com.example.TenantSystem.DTO;

import com.example.TenantSystem.Enum.InvitationStatus;
import com.example.TenantSystem.Enum.Role;

import java.time.LocalDateTime;

public class InvitationResponse {

        private Long id ;
        private String invitedEmail;

        private Role intendedRole ;
        private InvitationStatus status;

        private String invitedByName;

        private LocalDateTime  createdAt;
        private LocalDateTime updatedAt;

}
