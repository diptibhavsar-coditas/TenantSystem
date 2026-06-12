package com.example.TenantSystem.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class InvitationRequest {

    @Email
    @NotBlank
    private String invitedEmail;

    @NotNull
    private String intendedRole;

}
