package com.example.TenantSystem.service;

import com.example.TenantSystem.Entity.master.Invitation_token;
import com.example.TenantSystem.repository.InvitationTokenRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class InvitationService {

    private  final InvitationTokenRepository repository;
    private  final EmailService emailService;

    public  void inviteProvider(String email){
        String token = UUID.randomUUID().toString();

        Invitation_token invitation= Invitation_token.builder()
                .email(email)
                .token(token)
                .expiresAt(LocalDateTime.now().plusHours(48))
                .used(false)
                .build();

        repository.save(invitation);

        emailService.sendInvitationEmail(email,token);
    }

    public Invitation_token validateToken(String token){
        Invitation_token invitationToken= repository.findByToken(token).orElseThrow(()-> new RuntimeException("Invalid Invitation Token"));

        if(invitationToken.isUsed()){
            throw  new RuntimeException("Invitation Already used");
        }

        if(invitationToken.getExpiresAt().isBefore(LocalDateTime.now())){
            throw  new RuntimeException("Invitation Expired");
        }

        return invitationToken;
    }

    public void markedAsUse(String token){
        Invitation_token token1 = validateToken(token);
        token1.setUsed(true);
        repository.save(token1);
    }
}
