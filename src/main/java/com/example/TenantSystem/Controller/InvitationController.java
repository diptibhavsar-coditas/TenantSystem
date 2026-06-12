package com.example.TenantSystem.Controller;


import com.example.TenantSystem.DTO.InvitationRequest;
import com.example.TenantSystem.DTO.InvitationResponse;
import com.example.TenantSystem.Entity.master.Invitation;
import com.example.TenantSystem.service.InvitationService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/invitation")
public class InvitationController {

    private final InvitationService invitationService;

    public InvitationController(InvitationService invitationService) {
        this.invitationService = invitationService;
    }

    @PostMapping
    @PreAuthorize("hasRole('OWNER','MANAGEMENT')")
    public ResponseEntity<Invitation> sendInvitation(@Valid @RequestBody InvitationRequest request, Authentication authentication){

        return ResponseEntity.status(HttpStatus.CREATED).body(invitationService.sendInvitation(request,authentication.getName()));
    }

    @GetMapping
    public ResponseEntity<List<InvitationResponse>> getMyInvitations(@PathVariable Long invitationId ,Authentication authentication){
        return ResponseEntity.ok(invitationService.getInvitations(authentication.getName());
    }

    @GetMapping("/{invitationId}")
    public ResponseEntity<InvitationResponse> getInvitationById(
            @PathVariable Long invitationId,
            Authentication authentication) {

        return ResponseEntity.ok(invitationService.getInvitationById(
                invitationId,
                authentication.getName()));
    }

    @DeleteMapping("/{invitationId}")
    public ResponseEntity<String> cancelInvitation(@PathVariable Long invitationId ,Authentication authentication) {
        invitationService.cancelInvitation(invitationId ,authentication.getName());

        return ResponseEntity.ok("Invitation Cancelled Successfully");
    }

}
