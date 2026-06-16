package com.example.TenantSystem.repository;

import com.example.TenantSystem.Entity.master.Invitation_token;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface InvitationTokenRepository extends JpaRepository<Invitation_token,Long> {
        Optional<Invitation_token> findByToken(String token);

        Optional<Invitation_token> findByEmail(String email);

}
