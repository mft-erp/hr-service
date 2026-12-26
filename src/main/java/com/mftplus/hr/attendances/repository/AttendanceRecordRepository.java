package com.mftplus.hr.attendances.repository;

import com.mftplus.hr.attendances.enums.AttendanceStatus;
import com.mftplus.hr.attendances.model.AttendanceRecord;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

/**
 * مخزن دسترسی به سوابق تردد و کارکرد روزانه کارکنان.
 *
 * <p>امکان جست‌وجو و بازیابی سوابق حضور و غیاب را بر اساس تاریخ،
 * زمان ورود و خروج، شناسه کارمند، وضعیت حضور و غیاب، تخصیص شیفت،
 * تأخیر و اضافه‌کاری فراهم می‌کند.</p>
 *
 * @author siyavash-afeilyzadeh
 * @see AttendanceRecord
 * @since 1.0.0
 */
@Repository
public interface AttendanceRecordRepository extends JpaRepository<AttendanceRecord, UUID> {

    // region جست‌وجو بر اساس تاریخ

    Page<AttendanceRecord> findAllByWorkDate(LocalDate date, Pageable pageable);

    Page<AttendanceRecord> findAllByWorkDateBetween(
            LocalDate startDate,
            LocalDate endDate,
            Pageable pageable
    );

    // endregion

    // region جست‌وجو بر اساس زمان ورود و خروج

    Page<AttendanceRecord> findAllByWorkDateAndCheckInBefore(
            LocalDate date,
            Instant time,
            Pageable pageable
    );

    Page<AttendanceRecord> findAllByWorkDateAndCheckInAfter(
            LocalDate date,
            Instant time,
            Pageable pageable
    );

    Page<AttendanceRecord> findAllByWorkDateBetweenAndCheckInBefore(
            LocalDate startDate,
            LocalDate endDate,
            Instant time,
            Pageable pageable
    );

    Page<AttendanceRecord> findAllByWorkDateBetweenAndCheckInAfter(
            LocalDate startDate,
            LocalDate endDate,
            Instant time,
            Pageable pageable
    );

    Page<AttendanceRecord> findAllByWorkDateAndCheckOutBefore(
            LocalDate date,
            Instant time,
            Pageable pageable
    );

    Page<AttendanceRecord> findAllByWorkDateAndCheckOutAfter(
            LocalDate date,
            Instant time,
            Pageable pageable
    );

    Page<AttendanceRecord> findAllByWorkDateBetweenAndCheckOutBefore(
            LocalDate startDate,
            LocalDate endDate,
            Instant time,
            Pageable pageable
    );

    Page<AttendanceRecord> findAllByWorkDateBetweenAndCheckOutAfter(
            LocalDate startDate,
            LocalDate endDate,
            Instant time,
            Pageable pageable
    );

    // endregion

    // region جست‌وجو بر اساس کارمند

    Page<AttendanceRecord> findAllByEmployeeIdAndWorkDate(
            UUID employeeId,
            LocalDate date,
            Pageable pageable
    );

    Page<AttendanceRecord> findAllByEmployeeIdAndWorkDateBetween(
            UUID employeeId,
            LocalDate startDate,
            LocalDate endDate,
            Pageable pageable
    );

    Page<AttendanceRecord> findAllByEmployeeIdOrderByWorkDateDesc(
            UUID employeeId,
            Pageable pageable
    );

    boolean existsByEmployeeIdAndWorkDate(
            UUID employeeId,
            LocalDate date
    );

    // endregion

    // region جست‌وجوی زمان ورود و خروج یک کارمند

    Page<AttendanceRecord> findAllByEmployeeIdAndWorkDateAndCheckInBefore(
            UUID employeeId,
            LocalDate date,
            Instant time,
            Pageable pageable
    );

    Page<AttendanceRecord> findAllByEmployeeIdAndWorkDateAndCheckInAfter(
            UUID employeeId,
            LocalDate date,
            Instant time,
            Pageable pageable
    );

    Page<AttendanceRecord> findAllByEmployeeIdAndWorkDateBetweenAndCheckInBefore(
            UUID employeeId,
            LocalDate startDate,
            LocalDate endDate,
            Instant time,
            Pageable pageable
    );

    Page<AttendanceRecord> findAllByEmployeeIdAndWorkDateBetweenAndCheckInAfter(
            UUID employeeId,
            LocalDate startDate,
            LocalDate endDate,
            Instant time,
            Pageable pageable
    );

    Page<AttendanceRecord> findAllByEmployeeIdAndWorkDateAndCheckOutBefore(
            UUID employeeId,
            LocalDate date,
            Instant time,
            Pageable pageable
    );

    Page<AttendanceRecord> findAllByEmployeeIdAndWorkDateAndCheckOutAfter(
            UUID employeeId,
            LocalDate date,
            Instant time,
            Pageable pageable
    );

    Page<AttendanceRecord> findAllByEmployeeIdAndWorkDateBetweenAndCheckOutBefore(
            UUID employeeId,
            LocalDate startDate,
            LocalDate endDate,
            Instant time,
            Pageable pageable
    );

    Page<AttendanceRecord> findAllByEmployeeIdAndWorkDateBetweenAndCheckOutAfter(
            UUID employeeId,
            LocalDate startDate,
            LocalDate endDate,
            Instant time,
            Pageable pageable
    );

    // endregion

    // region جست‌وجو بر اساس وضعیت حضور و غیاب

    Page<AttendanceRecord> findAllByStatus(
            AttendanceStatus status,
            Pageable pageable
    );

    Page<AttendanceRecord> findAllByEmployeeIdAndStatus(
            UUID employeeId,
            AttendanceStatus status,
            Pageable pageable
    );

    Page<AttendanceRecord> findAllByStatusAndWorkDate(
            AttendanceStatus status,
            LocalDate date,
            Pageable pageable
    );

    Page<AttendanceRecord> findAllByStatusAndWorkDateBetween(
            AttendanceStatus status,
            LocalDate startDate,
            LocalDate endDate,
            Pageable pageable
    );

    // endregion

    // region جست‌وجو بر اساس تخصیص شیفت

    Page<AttendanceRecord> findAllByShiftAssignmentIsNull(Pageable pageable);

    Page<AttendanceRecord> findAllByShiftAssignmentId(
            UUID shiftAssignmentId,
            Pageable pageable
    );

    Page<AttendanceRecord> findAllByEmployeeIdAndShiftAssignmentId(
            UUID employeeId,
            UUID shiftAssignmentId,
            Pageable pageable
    );

    Page<AttendanceRecord> findAllByEmployeeIdAndShiftAssignmentIsNull(
            UUID employeeId,
            Pageable pageable
    );

    // endregion

    // region جست‌وجو بر اساس تأخیر و اضافه‌کاری

    Page<AttendanceRecord> findAllByLateMinutesGreaterThan(
            Integer minutes,
            Pageable pageable
    );

    Page<AttendanceRecord> findAllByWorkDateBetweenAndLateMinutesGreaterThan(
            LocalDate startDate,
            LocalDate endDate,
            Integer minutes,
            Pageable pageable
    );

    Page<AttendanceRecord> findAllByEmployeeIdAndLateMinutesGreaterThan(
            UUID employeeId,
            Integer minutes,
            Pageable pageable
    );

    Page<AttendanceRecord> findAllByOvertimeMinutesGreaterThan(
            Integer minutes,
            Pageable pageable
    );

    Page<AttendanceRecord> findAllByWorkDateBetweenAndOvertimeMinutesGreaterThan(
            LocalDate startDate,
            LocalDate endDate,
            Integer minutes,
            Pageable pageable
    );

    Page<AttendanceRecord> findAllByEmployeeIdAndOvertimeMinutesGreaterThan(
            UUID employeeId,
            Integer minutes,
            Pageable pageable
    );

    // endregion

    // region شناسایی سوابق تردد ناقص

    Page<AttendanceRecord> findAllByCheckInIsNull(Pageable pageable);

    Page<AttendanceRecord> findAllByWorkDateBetweenAndCheckInIsNull(
            LocalDate startDate,
            LocalDate endDate,
            Pageable pageable
    );

    Page<AttendanceRecord> findAllByCheckOutIsNull(Pageable pageable);

    Page<AttendanceRecord> findAllByWorkDateBetweenAndCheckOutIsNull(
            LocalDate startDate,
            LocalDate endDate,
            Pageable pageable
    );

    // endregion

}