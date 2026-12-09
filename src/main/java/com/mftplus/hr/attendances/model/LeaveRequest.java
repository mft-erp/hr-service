package com.mftplus.hr.attendances.model;

import com.mftplus.hr.attendances.enums.LeaveStatus;
import com.mftplus.hr.attendances.enums.LeaveType;
import com.mftplus.hr.core.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.time.LocalDate;
import java.util.UUID;

/**
 * این کلاس اطلاعات درخواست‌های مرخصی کارکنان را مدیریت می‌کند.
 * شامل بازه زمانی مرخصی، نوع درخواست، وضعیت بررسی، شناسه تأییدکننده و علت درخواست است.
 * از کلاس BaseEntity برای دریافت ویژگی‌های مشترک موجودیت‌ها ارث‌بری می‌کند.
 */
@Entity
@Table(name = "leave_requests")

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@SuperBuilder
public class LeaveRequest extends BaseEntity {

    // ====================== فیلدهای داخلی ======================

    // تاریخ شروع مرخصی
    @Column(nullable = false)
    private LocalDate startDate;

    // تاریخ پایان مرخصی
    @Column(nullable = false)
    private LocalDate endDate;

    // علت درخواست
    @Column(nullable = false, length = 100)
    private String reason;

    // ====================== فیلدهای ارجاعی ======================

    // کارمند
    @Column(name = "employee_id", nullable = false)
    private UUID employeeId;

    // تایید کننده مرخصی
    @Column(name = "user_id", nullable = false)
    private UUID approvedByUserId;

    // نوع مرخصی
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 15)
    private LeaveType type;

    // وضعیت مرخصی
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 12)
    private LeaveStatus status;
}
