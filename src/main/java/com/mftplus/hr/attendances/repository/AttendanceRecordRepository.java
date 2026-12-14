package com.mftplus.hr.attendances.repository;

import com.mftplus.hr.attendances.enums.AttendanceStatus;
import com.mftplus.hr.attendances.model.AttendanceRecord;
import com.mftplus.hr.attendances.model.ShiftAssignment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

/**
 * مخزن دسترسی به سوابق تردد و کارکرد روزانه کارکنان ({@link AttendanceRecord}).
 *
 * <p>قواعد مشترک همه متدهای جست‌وجو در این مخزن:
 * <ul>
 *   <li>{@code Between} هر دو سر بازه را شامل می‌شود (بازه بسته).</li>
 *   <li>{@code Before}، {@code After} و {@code GreaterThan} مقایسه اکید هستند
 *       و خود مقدار مرز در نتیجه نمی‌آید.</li>
 *   <li>متدهایی که {@link List} برمی‌گردانند، در صورت نبودن نتیجه لیست خالی
 *       برمی‌گردانند، نه {@code null}.</li>
 *   <li>پارامترها باید غیر {@code null} باشند.</li>
 * </ul>
 *
 * @author siyavash-afeilyzadeh
 * @see AttendanceRecord
 * @see ShiftAssignment
 * @since 1.0.0
 */
@Repository
public interface AttendanceRecordRepository extends JpaRepository<AttendanceRecord, UUID> {

    // region جست‌وجو بر اساس تاریخ

    List<AttendanceRecord> findAllByWorkDate(LocalDate date);

    List<AttendanceRecord> findAllByWorkDateBetween(
            LocalDate startDate,
            LocalDate endDate);

    // endregion

    // region جست‌وجو بر اساس زمان ورود و خروج

    List<AttendanceRecord> findAllByWorkDateAndCheckInBefore(
            LocalDate date,
            Instant time);

    List<AttendanceRecord> findAllByWorkDateAndCheckInAfter(
            LocalDate date,
            Instant time);

    List<AttendanceRecord> findAllByWorkDateBetweenAndCheckInBefore(
            LocalDate startDate,
            LocalDate endDate,
            Instant time);

    List<AttendanceRecord> findAllByWorkDateBetweenAndCheckInAfter(
            LocalDate startDate,
            LocalDate endDate,
            Instant time);

    List<AttendanceRecord> findAllByWorkDateAndCheckOutBefore(
            LocalDate date,
            Instant time);

    List<AttendanceRecord> findAllByWorkDateAndCheckOutAfter(
            LocalDate date,
            Instant time);

    List<AttendanceRecord> findAllByWorkDateBetweenAndCheckOutBefore(
            LocalDate startDate,
            LocalDate endDate,
            Instant time);

    List<AttendanceRecord> findAllByWorkDateBetweenAndCheckOutAfter(
            LocalDate startDate,
            LocalDate endDate,
            Instant time);

    // endregion

    // region جست‌وجو بر اساس کارمند

    List<AttendanceRecord> findAllByEmployeeIdAndWorkDate(
            UUID employeeId,
            LocalDate date);

    List<AttendanceRecord> findAllByEmployeeIdAndWorkDateBetween(
            UUID employeeId,
            LocalDate startDate,
            LocalDate endDate);

    List<AttendanceRecord> findAllByEmployeeIdOrderByWorkDateDesc(UUID employeeId);

    boolean existsByEmployeeIdAndWorkDate(
            UUID employeeId,
            LocalDate date);

    // endregion

    // region جست‌وجوی زمان ورود و خروج یک کارمند

    List<AttendanceRecord> findAllByEmployeeIdAndWorkDateAndCheckInBefore(
            UUID employeeId,
            LocalDate date,
            Instant time);

    List<AttendanceRecord> findAllByEmployeeIdAndWorkDateAndCheckInAfter(
            UUID employeeId,
            LocalDate date,
            Instant time);

    List<AttendanceRecord> findAllByEmployeeIdAndWorkDateBetweenAndCheckInBefore(
            UUID employeeId,
            LocalDate startDate,
            LocalDate endDate,
            Instant time);

    List<AttendanceRecord> findAllByEmployeeIdAndWorkDateBetweenAndCheckInAfter(
            UUID employeeId,
            LocalDate startDate,
            LocalDate endDate,
            Instant time);

    List<AttendanceRecord> findAllByEmployeeIdAndWorkDateAndCheckOutBefore(
            UUID employeeId,
            LocalDate date,
            Instant time);

    List<AttendanceRecord> findAllByEmployeeIdAndWorkDateAndCheckOutAfter(
            UUID employeeId,
            LocalDate date,
            Instant time);

    List<AttendanceRecord> findAllByEmployeeIdAndWorkDateBetweenAndCheckOutBefore(
            UUID employeeId,
            LocalDate startDate,
            LocalDate endDate,
            Instant time);

    List<AttendanceRecord> findAllByEmployeeIdAndWorkDateBetweenAndCheckOutAfter(
            UUID employeeId,
            LocalDate startDate,
            LocalDate endDate,
            Instant time);

    // endregion

    // region جست‌وجو بر اساس وضعیت حضور و غیاب

    List<AttendanceRecord> findAllByStatus(AttendanceStatus status);

    List<AttendanceRecord> findAllByEmployeeIdAndStatus(
            UUID employeeId,
            AttendanceStatus status);

    List<AttendanceRecord> findAllByStatusAndWorkDate(
            AttendanceStatus status,
            LocalDate date);

    List<AttendanceRecord> findAllByStatusAndWorkDateBetween(
            AttendanceStatus status,
            LocalDate startDate,
            LocalDate endDate);

    // endregion

    // region جست‌وجو بر اساس تخصیص شیفت

    List<AttendanceRecord> findAllByShiftAssignmentIsNull();

    List<AttendanceRecord> findAllByShiftAssignmentId(UUID shiftAssignmentId);

    List<AttendanceRecord> findAllByEmployeeIdAndShiftAssignmentId(
            UUID employeeId,
            UUID shiftAssignmentId);

    List<AttendanceRecord> findAllByEmployeeIdAndShiftAssignmentIsNull(UUID employeeId);

    // endregion

    // region جست‌وجو بر اساس تأخیر و اضافه‌کاری

    List<AttendanceRecord> findAllByLateMinutesGreaterThan(Integer minutes);

    List<AttendanceRecord> findAllByWorkDateBetweenAndLateMinutesGreaterThan(
            LocalDate startDate,
            LocalDate endDate,
            Integer minutes);

    List<AttendanceRecord> findAllByEmployeeIdAndLateMinutesGreaterThan(
            UUID employeeId,
            Integer minutes);

    List<AttendanceRecord> findAllByOvertimeMinutesGreaterThan(Integer minutes);

    List<AttendanceRecord> findAllByWorkDateBetweenAndOvertimeMinutesGreaterThan(
            LocalDate startDate,
            LocalDate endDate,
            Integer minutes);

    List<AttendanceRecord> findAllByEmployeeIdAndOvertimeMinutesGreaterThan(
            UUID employeeId,
            Integer minutes);

    // ====================== شناسایی سوابق تردد ناقص ======================

    List<AttendanceRecord> findAllByCheckInIsNull();

    List<AttendanceRecord> findAllByWorkDateBetweenAndCheckInIsNull(
            LocalDate startDate,
            LocalDate endDate);

    List<AttendanceRecord> findAllByCheckOutIsNull();

    List<AttendanceRecord> findAllByWorkDateBetweenAndCheckOutIsNull(
            LocalDate startDate,
            LocalDate endDate);

    // endregion

}
