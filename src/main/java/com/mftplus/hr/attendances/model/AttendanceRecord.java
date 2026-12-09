package com.mftplus.hr.attendances.model;

import com.mftplus.hr.attendances.enums.AttendanceStatus;
import com.mftplus.hr.core.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

/**
 * این کلاس اطلاعات مربوط به عملکرد واقعی حضور و غیاب کارکنان را ثبت و نگهداری می‌کند.
 * شامل زمان ورود و خروج، مجموع دقایق کارکرد، تأخیر، اضافه‌کاری و وضعیت حضور و غیاب است.
 * از طریق ارتباط با موجودیت‌های Employee و ShiftAssignment به اطلاعات کارمند و تخصیص شیفت مرتبط می‌شود.
 * از کلاس BaseEntity برای دریافت ویژگی‌های مشترک موجودیت‌ها ارث‌بری می‌کند.
 */
@Entity
@Table(name = "attendence_records")

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@SuperBuilder
public class AttendanceRecord extends BaseEntity {

    // ====================== فیلدهای داخلی ======================

    // تاریخ کارکرد
    @Column(nullable = false)
    private LocalDate workDate;

    // زمان ورود
    @Column
    private Instant checkIn;

    // زمان خروج
    @Column
    private Instant checkOut;

    // مجموع دقایق کارکرد
    @Column(nullable = false)
    private Integer workedMinutes;

    // مجموع دقایق تأخیر
    @Column(nullable = false)
    private Integer lateMinutes;

    // مجموع دقایق اضافه‌کاری
    @Column(nullable = false)
    private Integer overtimeMinutes;

    // ====================== فیلدهای ارجاعی ======================

    // وضعیت حضور و غیاب کارکنان
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 15)
    private AttendanceStatus status;

    // کارمند
    @Column(name = "employee_id", nullable = false)
    private UUID employeeId;

    // تخصیص شیفت
    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "shift_assignment_id", nullable = false)
    private ShiftAssignment shiftAssignment;
}
