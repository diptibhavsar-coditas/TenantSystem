package com.example.TenantSystem.DTO;

import jakarta.persistence.GeneratedValue;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class InvitationProviderRequest {

    @Email
    @NotNull
    private  String email;
}
