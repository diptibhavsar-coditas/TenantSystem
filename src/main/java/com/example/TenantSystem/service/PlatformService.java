package com.example.TenantSystem.service;
import com.example.TenantSystem.DTO.*;
import com.example.TenantSystem.Entity.master.Customer;
import com.example.TenantSystem.Entity.master.MeterTypeConfig;
import com.example.TenantSystem.Entity.tenant.Bill;
import com.example.TenantSystem.Entity.tenant.Complaints;
import com.example.TenantSystem.Entity.tenant.Portfolio;
import com.example.TenantSystem.Entity.tenant.ServiceLocation;
import com.example.TenantSystem.exception.BadRequestException;
import com.example.TenantSystem.exception.NotFoundException;
import com.example.TenantSystem.repository.BillRepository;
import com.example.TenantSystem.repository.ComplaintRepository;
import com.example.TenantSystem.repository.CustomerRepository;
import com.example.TenantSystem.repository.PortfolioRepository;
import com.example.TenantSystem.tenant.TenantSchemaService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class PlatformService {

    private final PortfolioRepository portfolioRepository;
    private final ServiceLocationRepository serviceLocationRepository;
    private final MeterTypeConfigRepository meterTypeConfigRepository;
    private final CustomerRepository customerRepository;
    private final BillRepository billRepository;
    private final ComplaintRepository complaintRepository;
    private final TenantSchemaService tenantSchemaService;

    public PlatformService(PortfolioRepository portfolioRepository,
                           ServiceLocationRepository serviceLocationRepository,
                           MeterTypeConfigRepository meterTypeConfigRepository,
                           CustomerRepository customerRepository,
                           BillRepository billRepository,
                           ComplaintRepository complaintRepository,
                           TenantSchemaService tenantSchemaService) {
        this.portfolioRepository = portfolioRepository;
        this.serviceLocationRepository = serviceLocationRepository;
        this.meterTypeConfigRepository = meterTypeConfigRepository;
        this.customerRepository = customerRepository;
        this.billRepository = billRepository;
        this.complaintRepository = complaintRepository;
        this.tenantSchemaService = tenantSchemaService;
    }

    public Portfolio createPortfolio(PortfolioRequest request) {
        ensure(request.tenantCode());
        return portfolioRepository.save(new Portfolio(request.tenantCode().toLowerCase(), request.salesOwnerEmail(), request.providerPocName(), request.providerPocEmail()));
    }

    public ServiceLocation createLocation(ServiceLocationRequest request) {
        ensure(request.tenantCode());
        return serviceLocationRepository.save(new ServiceLocation(request.tenantCode().toLowerCase(), request.stateName(), request.districtName(), request.cityName(), request.headEmail()));
    }

    public MeterTypeConfig createMeterConfig(MeterTypeConfigRequest request) {
        ensure(request.tenantCode());
        meterTypeConfigRepository.findByTenantCodeAndCategory(request.tenantCode().toLowerCase(), request.category())
                .ifPresent(existing -> {
                    throw new BadRequestException("Meter configuration already exists for this tenant and category");
                });
        return meterTypeConfigRepository.save(new MeterTypeConfig(
                request.tenantCode().toLowerCase(),
                request.category(),
                request.ratePerUnit(),
                request.requiredPhotoCount(),
                request.photoIntervalSeconds()));
    }

    public Customer createCustomer(CustomerRequest request) {
        ensure(request.tenantCode());
        return customerRepository.save(new Customer(
                request.tenantCode().toLowerCase(),
                request.fullName(),
                request.email(),
                request.addressLine(),
                request.stateName(),
                request.districtName(),
                request.cityName(),
                request.pincode(),
                request.areaName(),
                request.meterCategory()));
    }

    public Bill createBill(BillRequest request) {
        ensure(request.tenantCode());
        Customer customer = customerRepository.findById(request.customerId())
                .filter(c -> c.getTenantCode().equalsIgnoreCase(request.tenantCode()))
                .orElseThrow(() -> new NotFoundException("Customer not found for tenant"));
        MeterTypeConfig config = meterTypeConfigRepository
                .findByTenantCodeAndCategory(request.tenantCode().toLowerCase(), customer.getMeterCategory())
                .orElseThrow(() -> new BadRequestException("Meter rate is not configured for this customer category"));
        BigDecimal total = config.getRatePerUnit().multiply(BigDecimal.valueOf(request.unitsConsumed()));
        return billRepository.save(new Bill(request.tenantCode().toLowerCase(), request.customerId(), request.unitsConsumed(), total, request.dueDate()));
    }

    public Complaints createComplaint(ComplaintRequest request) {
        ensure(request.tenantCode());
        customerRepository.findById(request.customerId())
                .filter(c -> c.getTenantCode().equalsIgnoreCase(request.tenantCode()))
                .orElseThrow(() -> new NotFoundException("Customer not found for tenant"));
        return complaintRepository.save(new Complaints(request.tenantCode().toLowerCase(), request.customerId(), request.issueDescription()));
    }

    public Complaints updateComplaint(Long id, ComplaintActionRequest request) {
        Complaints complaint = complaintRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Complaint not found"));
        if (request.technicianEmail() != null && !request.technicianEmail().isBlank()) {
            complaint.assignTechnician(request.technicianEmail());
        }
        complaint.changeStatus(request.status());
        return complaintRepository.save(complaint);
    }

    public List<Portfolio> portfolios(String tenantCode) {
        return portfolioRepository.findByTenantCode(tenantCode.toLowerCase());
    }

    public List<ServiceLocation> locations(String tenantCode) {
        return serviceLocationRepository.findByTenantCode(tenantCode.toLowerCase());
    }

    public List<MeterTypeConfig> meterConfigs(String tenantCode) {
        return meterTypeConfigRepository.findByTenantCode(tenantCode.toLowerCase());
    }

    public List<Customer> customers(String tenantCode) {
        return customerRepository.findByTenantCode(tenantCode.toLowerCase());
    }

    public List<Bill> bills(String tenantCode) {
        return billRepository.findByTenantCode(tenantCode.toLowerCase());
    }

    public List<Complaints> complaints(String tenantCode) {
        return complaintRepository.findByTenantCode(tenantCode.toLowerCase());
    }

    private void ensure(String tenantCode) {
        tenantSchemaService.ensureTenantSchema(tenantCode.toLowerCase());
    }
}
