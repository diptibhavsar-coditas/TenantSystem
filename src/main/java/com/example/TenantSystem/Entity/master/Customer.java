package com.example.TenantSystem.Entity.master;


import com.example.TenantSystem.Enum.MeterCategory;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;

@Entity
@Table(name = "customers")
public class Customer extends BaseEntity {

    @Column(nullable = false, length = 60)
    private String tenantCode;

    @Column(nullable = false, length = 120)
    private String fullName;

    @Column(nullable = false, length = 160)
    private String email;

    @Column(nullable = false, length = 120)
    private String addressLine;

    @Column(nullable = false, length = 80)
    private String stateName;

    @Column(nullable = false, length = 80)
    private String districtName;

    @Column(nullable = false, length = 80)
    private String cityName;

    @Column(nullable = false, length = 10)
    private String pincode;

    @Column(nullable = false, length = 80)
    private String areaName;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 40)
    private MeterCategory meterCategory;

    protected Customer() {
    }

    public Customer(String tenantCode, String fullName, String email, String addressLine, String stateName, String districtName, String cityName, String pincode, String areaName, MeterCategory meterCategory) {
        this.tenantCode = tenantCode;
        this.fullName = fullName;
        this.email = email;
        this.addressLine = addressLine;
        this.stateName = stateName;
        this.districtName = districtName;
        this.cityName = cityName;
        this.pincode = pincode;
        this.areaName = areaName;
        this.meterCategory = meterCategory;
    }

    public String getTenantCode() {
        return tenantCode;
    }

    public String getFullName() {
        return fullName;
    }

    public String getEmail() {
        return email;
    }

    public String getAddressLine() {
        return addressLine;
    }

    public String getStateName() {
        return stateName;
    }

    public String getDistrictName() {
        return districtName;
    }

    public String getCityName() {
        return cityName;
    }

    public String getPincode() {
        return pincode;
    }

    public String getAreaName() {
        return areaName;
    }

    public MeterCategory getMeterCategory() {
        return meterCategory;
    }
}
