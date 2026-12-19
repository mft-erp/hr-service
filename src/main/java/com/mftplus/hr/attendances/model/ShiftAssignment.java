package com.mftplus.hr.attendances.model;

import com.mftplus.hr.attendances.enums.AttendanceStatus;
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
 *
 * <p> مشخصات شیفت کاری هر کارمند در روز کاری مشخص، اطلاعات شیفت تصیص یافته به کارمند
 * از طریق ارتباط با {@link Shift}، کارمند هدف و حضور و غیاب ({@link AttendanceStatus})
 * تجمیع می‌گردد.
 *
 * <p>ویژگی‌های مشترک موجودیت‌ها را از {@link BaseEntity} به ارث می‌برد.
 *
 * @author siyavash-afeilyzadeh
 * @see Shift
 * @see AttendanceStatus
 * @since 1.0.0
 */

@Entity
@Table(name = "shift_assignments")

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@SuperBuilder
public class ShiftAssignment extends BaseEntity {

    /**
     * روز کاری شیفت تخصیص یافته
     */
    @Column(name = "work_date", nullable = false)
    private LocalDate workDate;

    /**
     * <p> شیفت کاری هدف
     * <p>مالک رابطه با {@link Shift} است.
     */
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "shift_id", nullable = false)
    private Shift shift;

    /**
     * کارمند هدف
     */
    @Column(name = "employee_id", nullable = false)
    private UUID employeeId;

    /**
     * رکورد عملکرد در روز کاری شیفت
     */
    @OneToOne(mappedBy = "shiftAssignment")
    private AttendanceRecord attendanceRecord;
}
