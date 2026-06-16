package com.example.TenantSystem.Entity.tenant;
import com.example.TenantSystem.Entity.master.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "bills")
public class  Bill extends BaseEntity {

    @Column(nullable = false, length = 60)
    private String tenantCode;

    @Column(nullable = false)
    private Long customerId;

    @Column(nullable = false)
    private int unitsConsumed;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal totalAmount;

    @Column(nullable = false)
    private LocalDate dueDate;

    protected Bill() {
    }

    public Bill(String tenantCode, Long customerId, int unitsConsumed, BigDecimal totalAmount, LocalDate dueDate) {
        this.tenantCode = tenantCode;
        this.customerId = customerId;
        this.unitsConsumed = unitsConsumed;
        this.totalAmount = totalAmount;
        this.dueDate = dueDate;
    }

    public String getTenantCode() {
        return tenantCode;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public int getUnitsConsumed() {
        return unitsConsumed;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }
}
