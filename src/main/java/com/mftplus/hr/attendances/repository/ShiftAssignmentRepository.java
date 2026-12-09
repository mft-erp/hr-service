package com.mftplus.hr.attendances.repository;

import com.mftplus.hr.attendances.model.ShiftAssignment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

/**
 * مخزن دسترسی و مدیریت تخصیص شیفت‌های کاری به کارکنان.
 */
@Repository
public interface ShiftAssignmentRepository extends JpaRepository<ShiftAssignment, UUID> {

    // ====================== جست‌وجو بر اساس کارمند ======================

    // دریافت تخصیص‌های یک کارمند
    List<ShiftAssignment> findAllByEmployeeId(UUID employeeId);

    // دریافت تخصیص‌های یک کارمند در بازه زمانی
    List<ShiftAssignment> findAllByEmployeeIdAndWorkDateBetween(
            UUID employeeId,
            LocalDate startDate,
            LocalDate endDate);

    // دریافت تخصیص‌های یک کارمند در یک تاریخ
    List<ShiftAssignment> findAllByEmployeeIdAndWorkDate(
            UUID employeeId,
            LocalDate workDate);

    // ====================== جست‌وجو بر اساس تاریخ ======================

    // دریافت تخصیص‌های یک روز کاری
    List<ShiftAssignment> findAllByWorkDate(LocalDate workDate);

    // دریافت تخصیص‌ها در بازه زمانی
    List<ShiftAssignment> findAllByWorkDateBetween(
            LocalDate startDate,
            LocalDate endDate);

    // ====================== جست‌وجو بر اساس شیفت ======================

    // دریافت تخصیص‌های یک شیفت
    List<ShiftAssignment> findAllByShiftId(UUID shiftId);

    // دریافت تخصیص‌های یک شیفت در تاریخ مشخص
    List<ShiftAssignment> findAllByShiftIdAndWorkDate(
            UUID shiftId,
            LocalDate workDate);

    // ====================== بررسی وجود تخصیص ======================

    // بررسی تخصیص شیفت به کارمند در تاریخ مشخص
    boolean existsByEmployeeIdAndWorkDate(
            UUID employeeId,
            LocalDate workDate);

    // بررسی تخصیص شیفت به کارمند در تاریخ و شیفت مشخص
    boolean existsByEmployeeIdAndWorkDateAndShiftId(
            UUID employeeId,
            LocalDate workDate,
            UUID shiftId);

    // ====================== جست‌وجو بر اساس حضور و غیاب ======================

    // دریافت تخصیص‌های دارای سابقه حضور و غیاب
    List<ShiftAssignment> findAllByAttendanceRecordIsNotNull();

    // دریافت تخصیص‌های فاقد سابقه حضور و غیاب
    List<ShiftAssignment> findAllByAttendanceRecordIsNull();
}
