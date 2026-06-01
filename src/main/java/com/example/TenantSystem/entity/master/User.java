package com.example.TenantSystem.entity.master;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table( name = "users")
@RequiredArgsConstructor
@Setter
@Getter
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fullname;

    private String email;
    private String password;

    private Long phoneNo;


    @Enumerated(EnumType.STRING)
    private User_Type userType;

    private boolean isActive;

}
