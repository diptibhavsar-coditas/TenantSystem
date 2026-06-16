package com.example.TenantSystem.Controller;


import com.example.TenantSystem.DTO.InvitationProviderRequest;
import com.example.TenantSystem.service.InvitationService;
import jakarta.validation.Valid;
import jakarta.websocket.server.PathParam;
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

    @PostMapping("/send")
    @PreAuthorize("hasAnyRole('OWNER','MANAGEMENT')")
    public ResponseEntity<String> sendInvitation(@Valid @RequestBody InvitationProviderRequest request)
    {
        invitationService.inviteProvider(request.getEmail());
        return ResponseEntity.ok("Invitation Has been sent successfully");
    }

    @GetMapping("/validate")
    public ResponseEntity<String> validateInvitationToken(
            @RequestParam String token) {

        invitationService.validateToken(token);
        return  ResponseEntity.ok("Token Is Valid");
    }

//    @PostMapping("/register")
//    public ResponseEntity<String> registerProvider(@RequestParam String token ,@RequestBody ProviderRegistartionRequest request){
//        invitationService.validateToken(token);
//        invitationService.markedAsUse(token);
//
//        return ResponseEntity.ok("Provider Registered Successfully");
//    }
}
