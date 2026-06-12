package com.example.TenantSystem.repository;

import com.example.TenantSystem.Entity.master.Invitation;
import com.example.TenantSystem.Enum.InvitationStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.Optional;

public interface InvitationRepository extends JpaRepository<Invitation ,Long> {

    Optional<Invitation> findByToken(String token);

    Optional<Invitation> findByInvitedEmailAndStatus(String email , InvitationStatus status);

    Optional<Invitation> findById (Long invitationId);


    @Modifying
    @Query("""
        UPDATE Invitation i SET i.status = com.example.TenantSystem.Enums.InvitationStatus.EXPIRED
        WHERE i.status = com.example.com.example.TenantSystem.Enums.InvitationStatus.PENDING
          AND i.expiresAt < :now
        """)
    int expireOldInvitations(@Param("now") LocalDateTime now);
}
