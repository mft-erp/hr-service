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
 * درخواست مرخصی یک کارمند.
 *
 * <p>بازه زمانی مرخصی، نوع درخواست ({@link LeaveType})، وضعیت بررسی
 * ({@link LeaveStatus})، شناسه کاربر تأییدکننده و علت درخواست را نگهداری می‌کند.
 * کارمند و تأییدکننده با شناسه ارجاع داده می‌شوند، نه با رابطه JPA.
 *
 * <p>ویژگی‌های مشترک موجودیت‌ها را از {@link BaseEntity} به ارث می‌برد.
 *
 * @author siyavash-afeilyzadeh
 * @see LeaveType
 * @see LeaveStatus
 * @since 1.0.0
 */
@Entity
@Table(name = "leave_requests")

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@SuperBuilder
public class LeaveRequest extends BaseEntity {

    /**
     * تاریخ شروع مرخصی.
     */
    @Column(name = "start_date", nullable = false)
    private LocalDate startDate;

    /**
     * تاریخ پایان مرخصی.
     */
    @Column(name = "end_date", nullable = false)
    private LocalDate endDate;

    /**
     * علت درخواست مرخصی؛ حداکثر ۱۰۰ کاراکتر.
     */
    @Column(name = "reason", nullable = false, length = 100)
    private String reason;

    /**
     * شناسه کارمند درخواست‌دهنده (شناسه ساده است، نه رابطه JPA).
     */
    @Column(name = "employee_id", nullable = false)
    private UUID employeeId;

    /**
     * شناسه کاربری که مرخصی را تأیید کرده است (شناسه ساده است، نه رابطه JPA).
     */
    @Column(name = "user_id", nullable = false)
    private UUID approvedByUserId;

    /**
     * نوع مرخصی، حداکثر 15 کاراکتر
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "type", nullable = false, length = 15)
    private LeaveType type;

    /**
     * وضعیت بررسی درخواست مرخصی، حداکثر 12 کاراکتر
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 12)
    private LeaveStatus status;
}
