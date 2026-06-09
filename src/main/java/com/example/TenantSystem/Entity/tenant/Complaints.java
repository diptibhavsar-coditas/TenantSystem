package com.example.TenantSystem.Entity.tenant;

import com.example.TenantSystem.Enum.ComplaintStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.Null;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "complaints")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Complaints {

    @Column(nullable = false,length = 50)
    private String TenantCode;

    @Column(nullable = false,length =50 )
    private Long customerId;

    @Column(nullable = false,length = 500)
    private String issueDescription;

    @Column(nullable = false,length = 50)
    private String technicianEmail;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false,length = 40)
    private ComplaintStatus status = ComplaintStatus.OPEN;

}
