package com.mftplus.hr.attendances.model;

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
 * این کلاس مسئول ثبت و مدیریت تخصیص شیفت‌های کاری به کارکنان در تاریخ‌های مشخص است.
 * از طریق ارتباط با موجودیت‌های Employee و Shift، کارمند و الگوی شیفت اختصاص‌یافته به او را مشخص می‌کند.
 * از کلاس BaseEntity برای دریافت ویژگی‌های مشترک موجودیت‌ها ارث‌بری می‌کند.
 */
@Entity
@Table(name = "shift_assignments")

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@SuperBuilder
public class ShiftAssignment extends BaseEntity {

    // ====================== فیلدهای داخلی ======================

    // روز کاری
    @Column(nullable = false)
    private LocalDate workDate;

    // ====================== فیلدهای ارجاعی ======================

    // شیفت
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "shift_id", nullable = false)
    private Shift shift;

    // کارمند
    @Column(name = "employee_id", nullable = false)
    private UUID employeeId;

    // حضور و غیاب
    @OneToOne(mappedBy = "shiftAssignment")
    private AttendanceRecord attendanceRecord;
}
