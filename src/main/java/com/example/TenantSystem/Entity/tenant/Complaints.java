package com.example.TenantSystem.Entity.tenant;

import com.example.TenantSystem.Enum.ComplaintStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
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

    public Complaints(String lowerCase, @NotNull @Min(1) Long aLong, @NotBlank @Size(min = 10, max = 500) String s) {
    }

    public void assignTechnician(@Email String s) {
    }

    public void changeStatus(@NotNull ComplaintStatus status) {
        
    }
}
