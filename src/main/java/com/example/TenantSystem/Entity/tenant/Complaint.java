package com.example.TenantSystem.Entity.tenant;
import com.example.TenantSystem.Entity.master.BaseEntity;
import com.example.TenantSystem.Enum.ComplaintStatus;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;

@Entity
@Table(name = "complaints")
public class  Complaint extends BaseEntity {

    @Column(nullable = false, length = 60)
    private String tenantCode;

    @Column(nullable = false)
    private Long customerId;

    @Column(nullable = false, length = 500)
    private String issueDescription;

    @Column(length = 160)
    private String technicianEmail;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 40)
    private ComplaintStatus status = ComplaintStatus.OPEN;

    protected Complaint() {
    }

    public Complaint(String tenantCode, Long customerId, String issueDescription) {
        this.tenantCode = tenantCode;
        this.customerId = customerId;
        this.issueDescription = issueDescription;
    }

    public String getTenantCode() {
        return tenantCode;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public String getIssueDescription() {
        return issueDescription;
    }

    public String getTechnicianEmail() {
        return technicianEmail;
    }

    public ComplaintStatus getStatus() {
        return status;
    }

    public void assignTechnician(String technicianEmail) {
        this.technicianEmail = technicianEmail;
        this.status = ComplaintStatus.ASSIGNED_TO_TECHNICIAN;
    }

    public void changeStatus(ComplaintStatus status) {
        this.status = status;
    }
}
