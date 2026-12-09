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
 * مخزن دسترسی و مدیریت سوابق تردد و کارکرد روزانه کارکنان.
 */
@Repository
public interface AttendanceRecordRepository extends JpaRepository<AttendanceRecord, UUID> {

    // ====================== جست‌وجو بر اساس تاریخ ======================

    // کلیه سوابق تردد روز مشخص
    List<AttendanceRecord> findAllByWorkDate(LocalDate date);

    // کلیه سوابق تردد بازه زمانی هدف
    List<AttendanceRecord> findAllByWorkDateBetween(
            LocalDate startDate,
            LocalDate endDate);

    // ====================== جست‌وجو بر اساس زمان ورود و خروج ======================

    // کلیه سوابق ورود قبل از ساعت مشخص در روز مشخص
    List<AttendanceRecord> findAllByWorkDateAndCheckInBefore(
            LocalDate date,
            Instant time);

    // کلیه سوابق ورود بعد از ساعت مشخص در روز مشخص
    List<AttendanceRecord> findAllByWorkDateAndCheckInAfter(
            LocalDate date,
            Instant time);

    // کلیه سوابق ورود قبل از ساعت مشخص در بازه زمانی
    List<AttendanceRecord> findAllByWorkDateBetweenAndCheckInBefore(
            LocalDate startDate,
            LocalDate endDate,
            Instant time);

    // کلیه سوابق ورود بعد از ساعت مشخص در بازه زمانی
    List<AttendanceRecord> findAllByWorkDateBetweenAndCheckInAfter(
            LocalDate startDate,
            LocalDate endDate,
            Instant time);

    // کلیه سوابق خروج قبل از ساعت مشخص در روز مشخص
    List<AttendanceRecord> findAllByWorkDateAndCheckOutBefore(
            LocalDate date,
            Instant time);

    // کلیه سوابق خروج بعد از ساعت مشخص در روز مشخص
    List<AttendanceRecord> findAllByWorkDateAndCheckOutAfter(
            LocalDate date,
            Instant time);

    // کلیه سوابق خروج قبل از ساعت مشخص در بازه زمانی
    List<AttendanceRecord> findAllByWorkDateBetweenAndCheckOutBefore(
            LocalDate startDate,
            LocalDate endDate,
            Instant time);

    // کلیه سوابق خروج بعد از ساعت مشخص در بازه زمانی
    List<AttendanceRecord> findAllByWorkDateBetweenAndCheckOutAfter(
            LocalDate startDate,
            LocalDate endDate,
            Instant time);

    // ====================== جست‌وجو بر اساس کارمند ======================

    // کلیه سوابق تردد یک کارمند روز مشخص
    List<AttendanceRecord> findAllByEmployeeIdAndWorkDate(
            UUID employeeId,
            LocalDate date);

    // کلیه سوابق تردد یک کارمند بازه زمانی هدف
    List<AttendanceRecord> findAllByEmployeeIdAndWorkDateBetween(
            UUID employeeId,
            LocalDate startDate,
            LocalDate endDate);

    // دریافت سوابق تردد یک کارمند به ترتیب تاریخ
    List<AttendanceRecord> findAllByEmployeeIdOrderByWorkDateDesc(UUID employeeId);

    // بررسی وجود سابقه تردد یک کارمند در روز مشخص
    boolean existsByEmployeeIdAndWorkDate(
            UUID employeeId,
            LocalDate date);

    // ====================== جست‌وجوی زمان ورود و خروج کارمند ======================

    // کلیه سوابق ورود یک کارمند قبل از ساعت مشخص در روز مشخص
    List<AttendanceRecord> findAllByEmployeeIdAndWorkDateAndCheckInBefore(
            UUID employeeId,
            LocalDate date,
            Instant time);

    // کلیه سوابق ورود یک کارمند بعد از ساعت مشخص در روز مشخص
    List<AttendanceRecord> findAllByEmployeeIdAndWorkDateAndCheckInAfter(
            UUID employeeId,
            LocalDate date,
            Instant time);

    // کلیه سوابق ورود یک کارمند قبل از ساعت مشخص در بازه زمانی
    List<AttendanceRecord> findAllByEmployeeIdAndWorkDateBetweenAndCheckInBefore(
            UUID employeeId,
            LocalDate startDate,
            LocalDate endDate,
            Instant time);

    // کلیه سوابق ورود یک کارمند بعد از ساعت مشخص در بازه زمانی
    List<AttendanceRecord> findAllByEmployeeIdAndWorkDateBetweenAndCheckInAfter(
            UUID employeeId,
            LocalDate startDate,
            LocalDate endDate,
            Instant time);

    // کلیه سوابق خروج یک کارمند قبل از ساعت مشخص در روز مشخص
    List<AttendanceRecord> findAllByEmployeeIdAndWorkDateAndCheckOutBefore(
            UUID employeeId,
            LocalDate date,
            Instant time);

    // کلیه سوابق خروج یک کارمند بعد از ساعت مشخص در روز مشخص
    List<AttendanceRecord> findAllByEmployeeIdAndWorkDateAndCheckOutAfter(
            UUID employeeId,
            LocalDate date,
            Instant time);

    // کلیه سوابق خروج یک کارمند قبل از ساعت مشخص در بازه زمانی
    List<AttendanceRecord> findAllByEmployeeIdAndWorkDateBetweenAndCheckOutBefore(
            UUID employeeId,
            LocalDate startDate,
            LocalDate endDate,
            Instant time);

    // کلیه سوابق خروج یک کارمند بعد از ساعت مشخص در بازه زمانی
    List<AttendanceRecord> findAllByEmployeeIdAndWorkDateBetweenAndCheckOutAfter(
            UUID employeeId,
            LocalDate startDate,
            LocalDate endDate,
            Instant time);

    // ====================== جست‌وجو بر اساس وضعیت حضور و غیاب ======================

    // دریافت سوابق تردد بر اساس وضعیت حضور و غیاب کارکنان
    List<AttendanceRecord> findAllByStatus(AttendanceStatus status);

    // دریافت سوابق تردد بر اساس وضعیت حضور و غیاب یک کارمند
    List<AttendanceRecord> findAllByEmployeeIdAndStatus(
            UUID employeeId,
            AttendanceStatus status);

    // دریافت سوابق تردد بر اساس وضعیت و تاریخ مشخص
    List<AttendanceRecord> findAllByStatusAndWorkDate(
            AttendanceStatus status,
            LocalDate date);

    // دریافت سوابق تردد بر اساس وضعیت در بازه زمانی مشخص
    List<AttendanceRecord> findAllByStatusAndWorkDateBetween(
            AttendanceStatus status,
            LocalDate startDate,
            LocalDate endDate);

    // ====================== جست‌وجو بر اساس تخصیص شیفت ======================

    // دریافت سوابق تردد بدون تخصیص شیفت
    List<AttendanceRecord> findAllByShiftAssignmentIsNull();

    // دریافت سوابق تردد یک تخصیص شیفت مشخص
    List<AttendanceRecord> findAllByShiftAssignmentId(UUID shiftAssignmentId);

    // دریافت سوابق تردد یک کارمند با تخصیص شیفت مشخص
    List<AttendanceRecord> findAllByEmployeeIdAndShiftAssignmentId(
            UUID employeeId,
            UUID shiftAssignmentId);

    // دریافت سوابق تردد یک کارمند بدون تخصیص شیفت
    List<AttendanceRecord> findAllByEmployeeIdAndShiftAssignmentIsNull(UUID employeeId);

    // ====================== جست‌وجو بر اساس تأخیر و اضافه‌کاری ======================

    // دریافت سوابق تردد دارای تأخیر
    List<AttendanceRecord> findAllByLateMinutesGreaterThan(Integer minutes);

    // دریافت سوابق تردد دارای تأخیر در بازه زمانی مشخص
    List<AttendanceRecord> findAllByWorkDateBetweenAndLateMinutesGreaterThan(
            LocalDate startDate,
            LocalDate endDate,
            Integer minutes);

    // دریافت سوابق تردد دارای تأخیر یک کارمند
    List<AttendanceRecord> findAllByEmployeeIdAndLateMinutesGreaterThan(
            UUID employeeId,
            Integer minutes);

    // دریافت سوابق تردد دارای اضافه‌کاری
    List<AttendanceRecord> findAllByOvertimeMinutesGreaterThan(Integer minutes);

    // دریافت سوابق تردد دارای اضافه‌کاری در بازه زمانی مشخص
    List<AttendanceRecord> findAllByWorkDateBetweenAndOvertimeMinutesGreaterThan(
            LocalDate startDate,
            LocalDate endDate,
            Integer minutes);

    // دریافت سوابق تردد دارای اضافه‌کاری یک کارمند
    List<AttendanceRecord> findAllByEmployeeIdAndOvertimeMinutesGreaterThan(
            UUID employeeId,
            Integer minutes);

    // ====================== شناسایی سوابق تردد ناقص ======================

    // دریافت سوابق تردد فاقد زمان ورود
    List<AttendanceRecord> findAllByCheckInIsNull();

    // دریافت سوابق تردد فاقد زمان ورود در بازه زمانی مشخص
    List<AttendanceRecord> findAllByWorkDateBetweenAndCheckInIsNull(
            LocalDate startDate,
            LocalDate endDate);

    // دریافت سوابق تردد فاقد زمان خروج
    List<AttendanceRecord> findAllByCheckOutIsNull();

    // دریافت سوابق تردد فاقد زمان خروج در بازه زمانی مشخص
    List<AttendanceRecord> findAllByWorkDateBetweenAndCheckOutIsNull(
            LocalDate startDate,
            LocalDate endDate);
}
