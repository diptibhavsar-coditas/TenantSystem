package com.example.TenantSystem.Entity.master;


import com.example.TenantSystem.Enum.MeterCategory;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "customers")
public class Customer extends BaseEntity {

    @Column(nullable = false,length = 60)
    private String tenantCode;

    @Column(nullable = false,length = 100)
    private String fullName;

    @Column(nullable = false,length = 50)
    private String email;

    @Column(nullable = false, length=100)
    private String addresLine;

    @Column(nullable = false, length=100)
    private String areaName;

    @Column(nullable = false, length=20)
    private String district;

    @Column(nullable = false, length=20)
    private String City;

    @Column(nullable = false, length=20)
    private String State;

    @Column(nullable = false)
    private Long pinCode;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 40)
    private MeterCategory meterCategory;


    public Customer(String lowerCase, @NotBlank @Size(min = 2, max = 120) String fullName, @Email @NotBlank String email, @NotBlank @Size(min = 5, max = 120) String addresLine, @NotBlank @Size(min = 2, max = 80) String areaName, @NotBlank @Size(min = 2, max = 80) String district, @NotBlank @Size(min = 2, max = 80) String city, @NotBlank @Size(min = 2, max = 80) String state, @NotBlank @Pattern(regexp = "^[1-9][0-9]{5}$") String pincode, @NotNull MeterCategory meterCategory) {
    }
}
