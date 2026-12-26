package com.mftplus.hr.attendances.repository;

import com.mftplus.hr.attendances.model.ShiftAssignment;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

/**
 * مخزن دسترسی و مدیریت تخصیص شیفت‌های کاری به کارکنان.
 *
 * <p>امکان جست‌وجو و بازیابی تخصیص شیفت‌ها را بر اساس کارمند،
 * تاریخ، شیفت و وضعیت ثبت حضور و غیاب فراهم می‌کند.</p>
 *
 * @author siyavash-afeilyzadeh
 * @see ShiftAssignment
 * @since 1.0.0
 */
@Repository
public interface ShiftAssignmentRepository extends JpaRepository<ShiftAssignment, UUID> {

    // region جست‌وجو بر اساس کارمند

    Page<ShiftAssignment> findAllByEmployeeId(
            UUID employeeId,
            Pageable pageable
    );

    Page<ShiftAssignment> findAllByEmployeeIdAndWorkDateBetween(
            UUID employeeId,
            LocalDate startDate,
            LocalDate endDate,
            Pageable pageable
    );

    Page<ShiftAssignment> findAllByEmployeeIdAndWorkDate(
            UUID employeeId,
            LocalDate workDate,
            Pageable pageable
    );

    // endregion

    // region جست‌وجو بر اساس تاریخ

    Page<ShiftAssignment> findAllByWorkDate(
            LocalDate workDate,
            Pageable pageable
    );

    Page<ShiftAssignment> findAllByWorkDateBetween(
            LocalDate startDate,
            LocalDate endDate,
            Pageable pageable
    );

    // endregion

    // region جست‌وجو بر اساس شیفت

    Page<ShiftAssignment> findAllByShiftId(
            UUID shiftId,
            Pageable pageable
    );

    Page<ShiftAssignment> findAllByShiftIdAndWorkDate(
            UUID shiftId,
            LocalDate workDate,
            Pageable pageable
    );

    // endregion

    // region بررسی وجود تخصیص

    boolean existsByEmployeeIdAndWorkDate(
            UUID employeeId,
            LocalDate workDate
    );

    boolean existsByEmployeeIdAndWorkDateAndShiftId(
            UUID employeeId,
            LocalDate workDate,
            UUID shiftId
    );

    // endregion

    // region جست‌وجو بر اساس حضور و غیاب

    Page<ShiftAssignment> findAllByAttendanceRecordIsNotNull(Pageable pageable);

    Page<ShiftAssignment> findAllByAttendanceRecordIsNull(Pageable pageable);

    List<ShiftAssignment> id(UUID id);

    // endregion

}