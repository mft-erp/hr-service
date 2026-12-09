package com.mftplus.hr.personnels.model;

import com.mftplus.hr.core.entity.BaseEntity;
import com.mftplus.hr.personnels.enums.ContractStatus;
import com.mftplus.hr.personnels.enums.ContractType;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * این کلاس برای نگهداری اطلاعات قراردادهای استخدامی کارکنان است.
 * اطلاعاتی مانند شماره قرارداد، تاریخ شروع و پایان، نوع و وضعیت قرارداد،
 * حقوق پایه و ساعات کاری هفتگی در این کلاس ثبت می‌شوند.
 *
 * هر قرارداد به یک کارمند مرتبط است و یک کارمند می‌تواند چند قرارداد
 * در طول دوران همکاری خود داشته باشد.
 */
@Entity
@Table(name = "employment_contracts")

@Getter
@Setter
@NoArgsConstructor
@SuperBuilder
public class EmploymentContract extends BaseEntity {

    // شماره قرارداد
    @Column(nullable = false, unique = true, length = 50)
    private String contractNumber;

    // تاریخ شروع قرارداد
    @Column(nullable = false)
    private LocalDate startDate;

    // تاریخ پایان قرارداد
    private LocalDate endDate;

    // نوع قرارداد، مانند دائم، موقت، قراردادی یا پاره‌وقت
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private ContractType type;

    // وضعیت قرارداد؛ به‌صورت پیش‌فرض پیش‌نویس است.
    @Builder.Default
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private ContractStatus status = ContractStatus.DRAFT;

    // حقوق پایه قرارداد
    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal baseSalary;

    // تعداد ساعات کاری هفتگی قرارداد
    @Column(nullable = false, precision = 5, scale = 2)
    private BigDecimal weeklyWorkingHours;

    // توضیحات تکمیلی قرارداد
    @Column(length = 500)
    private String description;

    // کارمندی که این قرارداد برای او ثبت شده است.
    // هر قرارداد متعلق به یک کارمند است، اما کارمند می‌تواند چند قرارداد داشته باشد.
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "employee_id", nullable = false)
    private Employee employee;
}