package com.mftplus.hr.attendances.repository;

import com.mftplus.hr.attendances.model.ShiftAssignment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

/**
 * مخزن دسترسی و مدیریت تخصیص شیفت‌های کاری به کارکنان ({@link ShiftAssignment}).
 *
 * <p>قواعد مشترک همه متدهای جست‌وجو در این مخزن:
 * <ul>
 *   <li>{@code Between} هر دو سر بازه را شامل می‌شود (بازه بسته).</li>
 *   <li>متدهایی که {@link List} برمی‌گردانند، در صورت نبودن نتیجه لیست خالی
 *       برمی‌گردانند، نه {@code null}.</li>
 *   <li>پارامترها باید غیر {@code null} باشند.</li>
 * </ul>
 *
 * @author siyavash-afeilyzadeh
 * @since 1.0.0
 */
@Repository
public interface ShiftAssignmentRepository extends JpaRepository<ShiftAssignment, UUID> {

    // region جست‌وجو بر اساس کارمند

    List<ShiftAssignment> findAllByEmployeeId(UUID employeeId);

    List<ShiftAssignment> findAllByEmployeeIdAndWorkDateBetween(
            UUID employeeId,
            LocalDate startDate,
            LocalDate endDate);

    List<ShiftAssignment> findAllByEmployeeIdAndWorkDate(
            UUID employeeId,
            LocalDate workDate);

    // endregion

    // region جست‌وجو بر اساس تاریخ

    List<ShiftAssignment> findAllByWorkDate(LocalDate workDate);

    List<ShiftAssignment> findAllByWorkDateBetween(
            LocalDate startDate,
            LocalDate endDate);

    // endregion

    // region جست‌وجو بر اساس شیفت

    List<ShiftAssignment> findAllByShiftId(UUID shiftId);

    List<ShiftAssignment> findAllByShiftIdAndWorkDate(
            UUID shiftId,
            LocalDate workDate);

    // endregion

    // region بررسی وجود تخصیص

    boolean existsByEmployeeIdAndWorkDate(
            UUID employeeId,
            LocalDate workDate);

    boolean existsByEmployeeIdAndWorkDateAndShiftId(
            UUID employeeId,
            LocalDate workDate,
            UUID shiftId);

    // endregion

    // region جست‌وجو بر اساس حضور و غیاب

    List<ShiftAssignment> findAllByAttendanceRecordIsNotNull();

    List<ShiftAssignment> findAllByAttendanceRecordIsNull();

    // endregion
}
