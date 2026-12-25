package com.mftplus.hr.personnels.model;

import com.mftplus.hr.core.entity.BaseEntity;
import com.mftplus.hr.personnels.enums.ContractStatus;
import com.mftplus.hr.personnels.enums.ContractType;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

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
    @Column(name= "contract_number",nullable = false, unique = true, length = 50)
    private String contractNumber;

    // تاریخ شروع قرارداد
    @Column(name= "start_date",nullable = false)
    private LocalDate startDate;

    // تاریخ پایان قرارداد
    @Column(name= "end_date")
    private LocalDate endDate;

    // نوع قرارداد، مانند دائم، موقت، قراردادی یا پاره‌وقت
    @Enumerated(EnumType.STRING)
    @Column(name= "contract_type",nullable = false)
    private ContractType type;

    // وضعیت قرارداد؛ به‌صورت پیش‌فرض پیش‌نویس است.
    @Builder.Default
    @Enumerated(EnumType.STRING)
    @Column(name= "contract_status",nullable = false)
    private ContractStatus status = ContractStatus.DRAFT;

    // حقوق پایه قرارداد
    @Column(name= "base_salary",nullable = false, precision = 19, scale = 2)
    private BigDecimal baseSalary;

    // تعداد ساعات کاری هفتگی قرارداد
    @Column(name= "weekly_working_hours",nullable = false, precision = 5, scale = 2)
    private BigDecimal weeklyWorkingHours;

    // توضیحات تکمیلی قرارداد
    @Column(name= "description",length = 500)
    private String description;

    // کارمندی که این قرارداد برای او ثبت شده است.
    // هر قرارداد متعلق به یک کارمند است، اما کارمند می‌تواند چند قرارداد داشته باشد.
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "employee_id", nullable = false)
    private Employee employee;

    // فهرست پیوست‌های مربوط به این قرارداد
    @Builder.Default
    @OneToMany(mappedBy = "employmentContract")
    private List<ContractAttachment> attachments = new ArrayList<>();
}