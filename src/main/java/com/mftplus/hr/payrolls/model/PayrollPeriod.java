package com.mftplus.hr.payrolls.model;

import com.mftplus.hr.core.entity.BaseEntity;
import com.mftplus.hr.payrolls.enums.PayrollStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "payroll_periods")

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@SuperBuilder
public class PayrollPeriod extends BaseEntity {

    // ====================== فیلدهای داخلی ======================

    // عنوان دوره حقوقی
    @Column(name = "title",nullable = false, length = 30)
    //todo:
//    @NotBlank("عنوان دوره حقوقی نباید خالی باشد")
    private String title;

    // تاریخ آغاز دوره
    @Column(nullable = false)
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    //todo:
//    @NotNull("تاریخ آغاز دوره الزامی است")
    private LocalDate startDate;

    // تاریخ پایان دوره
    //todo:
    // @NotNull("تاریخ پایان دوره الزامی است")
    @Column(nullable = false)
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate endDate;

    // ====================== فیلدهای ارجاعی ======================

    // وضعیت دوره حقوقی
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 12)
    private PayrollStatus status;

    // فیش های حقوقی دوره
    @OneToMany(
            mappedBy = "payrollPeriod",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<Payslip> payslips = new ArrayList<>();
}
