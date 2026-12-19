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
 * رکورد عملکرد واقعی حضور و غیاب یک کارمند در یک روز کاری.
 *
 * <p>زمان ورود و خروج، مجموع دقایق کارکرد، تأخیر و اضافه‌کاری و وضعیت
 * حضور و غیاب ({@link AttendanceStatus}) را نگهداری می‌کند. هر رکورد با
 * شناسه به یک کارمند اشاره دارد و دقیقاً به یک {@link ShiftAssignment} وابسته است.
 *
 * <p>ویژگی‌های مشترک موجودیت‌ها را از {@link BaseEntity} به ارث می‌برد.
 *
 * @author siyavash-afeilyzadeh
 * @see ShiftAssignment
 * @see AttendanceStatus
 * @since 1.0.0
 */
@Entity
@Table(name = "attendance_records")

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@SuperBuilder
public class AttendanceRecord extends BaseEntity {

    /**
     * تاریخ روز کاری که این رکورد به آن مربوط است.
     */
    @Column(name = "work_date", nullable = false)
    private LocalDate workDate;

    /**
     * زمان ورود کارمند؛ اگر ورودی ثبت نشده باشد {@code null} است.
     */
    @Column(name = "check_in")
    private Instant checkIn;

    /**
     * زمان خروج کارمند؛ اگر خروجی ثبت نشده باشد {@code null} است.
     */
    @Column(name = "check_out")
    private Instant checkOut;

    /**
     * مجموع دقایق کارکرد در این روز.
     */
    @Column(name = "worked_minutes", nullable = false)
    private Integer workedMinutes;

    /**
     * مجموع دقایق تأخیر در این روز.
     */
    @Column(name = "late_minutes", nullable = false)
    private Integer lateMinutes;

    /**
     * مجموع دقایق اضافه‌کاری در این روز.
     */
    @Column(name = "overtime_minutes", nullable = false)
    private Integer overtimeMinutes;

    /**
     * وضعیت حضور و غیاب کارمند در این روز، حداکثر 15 کاراکتر
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 15)
    private AttendanceStatus status;

    /**
     * شناسه کارمند (شناسه ساده است، نه رابطه JPA).
     */
    @Column(name = "employee_id", nullable = false)
    private UUID employeeId;

    /**
     * تخصیص شیفتی که این رکورد برای آن ثبت شده است؛ به‌صورت lazy بارگذاری می‌شود.
     */
    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "shift_assignment_id", nullable = false)
    private ShiftAssignment shiftAssignment;
}
