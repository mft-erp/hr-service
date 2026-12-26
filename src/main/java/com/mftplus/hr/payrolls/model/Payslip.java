package com.mftplus.hr.payrolls.model;

import com.mftplus.hr.core.entity.BaseEntity;
import com.mftplus.hr.payrolls.enums.PayslipStatus;
import com.mftplus.hr.personnels.model.Employee;
import com.mftplus.hr.personnels.model.EmploymentContract;
import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "payslips")

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@SuperBuilder
public class Payslip extends BaseEntity {

    // ====================== فیلدهای داخلی ======================

    // حقوق پایه
    @Column(nullable = false, precision = 19, scale = 2)
    @DecimalMin(value = "0.00")
    private BigDecimal baseSalary;

    // ساعات کارکرد
    @Column(nullable = false, precision = 19, scale = 2)
    @DecimalMin(value = "0.00")
    private BigDecimal workedHours;

    // ساعات اضافه کاری
    @Column(nullable = false, precision = 19, scale = 2)
    @DecimalMin(value = "0.00")
    private BigDecimal overTimeHours;

    // ساعات کسرکاری
    @Column(nullable = false, precision = 19, scale = 2)
    @DecimalMin(value = "0.00")
    private BigDecimal underTimeHours;

    // حقوق ناخالص
    @Column(nullable = false, precision = 19, scale = 2)

    private BigDecimal grossSalary;

    // مجموع کسورات
    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal totalDeductions;

    // حقوق خالص
    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal netSalary;

    // ====================== فیلدهای ارجاعی ======================

    // وضعیت فیش
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private PayslipStatus status;

    // کارمند
    @Column(name = "employee_id", nullable = false)
    private UUID employeeId;

    // قرارداد کارمند
    @Column(name = "employee_contract_id", nullable = false)
    private UUID employeeContractId;

    // لیست اقلام حقوقی
    @OneToMany(
            mappedBy = "payslip",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<PayslipItem> payslipItems = new ArrayList<>();

    // دوره حقوقی فیش
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "payroll_period_id", nullable = false)
    private PayrollPeriod payrollPeriod;


    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "employee_id", nullable = false)
    private Employee employee;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "employment_contract_id", nullable = false)
    private EmploymentContract employmentContract;

}
