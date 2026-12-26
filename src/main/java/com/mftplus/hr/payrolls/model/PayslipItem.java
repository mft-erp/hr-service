package com.mftplus.hr.payrolls.model;

import com.mftplus.hr.core.entity.BaseEntity;
import com.mftplus.hr.payrolls.enums.PayslipStatus;
import com.mftplus.hr.payrolls.enums.SalaryItemCategory;
import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;

@Entity
@Table(name = "payslip_items")

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@SuperBuilder
public class PayslipItem extends BaseEntity {

    // ====================== فیلدهای داخلی ======================

    // نام قلم حقوقی
    @Column(nullable = false, length = 150)
    private String name;

    // مقدار قلم حقوقی
    @Column(nullable = false, precision = 19, scale = 2)
    @DecimalMin(value = "0.00")
    private BigDecimal amount;

    // توضیحات
    @Column(nullable = false, length = 150)
    private String description;

    // ====================== فیلدهای ارجاعی ======================

    // دسته قلم حقوقی
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private PayslipStatus status;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private SalaryItemCategory category;

    // فیش حقوقی مالک قلم حقوقی
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "payslip_id", nullable = false)
    private Payslip payslip;


    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "salayItemType_id" , nullable = false)
    private SalaryItemType salaryItemType;

}
