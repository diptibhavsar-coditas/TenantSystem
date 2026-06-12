package com.example.TenantSystem.service;

import com.example.TenantSystem.DTO.InvitationRequest;
import com.example.TenantSystem.DTO.InvitationResponse;
import com.example.TenantSystem.Entity.master.Invitation;
import com.example.TenantSystem.Enum.Role;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InvitationService {

    private final Invitation invitation;

    private final Role role;

    public InvitationService(Invitation invitation, Role role) {
        this.invitation = invitation;
        this.role = role;
    }

    public List<InvitationResponse> getInvitations(String name) {

    }

    public Invitation sendInvitation(@Valid InvitationRequest request, String name) {


    }

    public InvitationResponse getInvitationById(Long invitationId, String name) {
        return null;
    }

    public void cancelInvitation(Long invitationId, String name) {

    }
}
