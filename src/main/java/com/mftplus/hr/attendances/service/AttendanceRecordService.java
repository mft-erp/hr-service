package com.mftplus.hr.attendances.service;

import com.mftplus.hr.attendances.enums.AttendanceStatus;
import com.mftplus.hr.attendances.exception.AttendanceRecordNotFoundException;
import com.mftplus.hr.attendances.model.AttendanceRecord;
import com.mftplus.hr.attendances.repository.AttendanceRecordRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

/**
 * این کلاس عملیات مدیریتی مربوط به سوابق حضور و غیاب را انجام می‌دهد.
 * شامل ثبت، ویرایش، حذف و بازیابی اطلاعات ورود، خروج، مدت کارکرد، تأخیر و اضافه‌کاری است.
 * Note: @Transactional(readOnly = true) -->
 *  برای متدهایی که فقط اطلاعات رو از دیتابیس می‌خونن و هیچ تغییری در داده‌ها ایجاد نمی‌کنن
 */
@Service
@Transactional
public class AttendanceRecordService {

    // ====================== فیلدهای داخلی ======================

    // مخزن دسترسی و مدیریت اطلاعات سوابق حضور و غیاب
    private AttendanceRecordRepository repository;

    // ====================== سازنده کلاس ======================

    // مقداردهی مخزن اطلاعات سوابق حضور و غیاب
    public AttendanceRecordService(AttendanceRecordRepository repository) {
        this.repository = repository;
    }

    // ====================== عملیات CRUD ======================

    // ثبت اطلاعات سوابق حضور و غیاب
    public void save(AttendanceRecord attendanceRecord) {
        repository.save(attendanceRecord);
    }

    // ویرایش اطلاعات سوابق حضور و غیاب
    public void update(AttendanceRecord attendanceRecord) {
        repository.save(attendanceRecord);
    }

    // حذف سوابق حضور و غیاب بر اساس شناسه
    public void delete(UUID id) {
        repository.deleteById(id);
    }

    // جست‌وجوی سابقه حضور و غیاب بر اساس شناسه
    @Transactional(readOnly = true)
    public AttendanceRecord findById(UUID id) {
        return repository.findById(id).orElseThrow(
                () -> new AttendanceRecordNotFoundException(id)
        );
    }

    // جست‌وجوی کل سوابق حضور و غیاب
    @Transactional(readOnly = true)
    public List<AttendanceRecord> findAll() {
        return repository.findAll();
    }

    // ====================== جست‌وجو بر اساس تاریخ ======================

    // کلیه سوابق تردد روز مشخص
    @Transactional(readOnly = true)
    public List<AttendanceRecord> findAllByWorkDate(LocalDate date) {
        return repository.findAllByWorkDate(date);
    }

    // کلیه سوابق تردد بازه زمانی هدف
    @Transactional(readOnly = true)
    public List<AttendanceRecord> findAllByWorkDateBetween(
            LocalDate startDate,
            LocalDate endDate) {
        return repository.findAllByWorkDateBetween(startDate, endDate);
    }

    // ====================== جست‌وجو بر اساس زمان ورود و خروج ======================

    // کلیه سوابق ورود قبل از ساعت مشخص در روز مشخص
    @Transactional(readOnly = true)
    public List<AttendanceRecord> findAllByWorkDateAndCheckInBefore(
            LocalDate date,
            Instant time) {
        return repository.findAllByWorkDateAndCheckInBefore(date, time);
    }

    // کلیه سوابق ورود بعد از ساعت مشخص در روز مشخص
    @Transactional(readOnly = true)
    public List<AttendanceRecord> findAllByWorkDateAndCheckInAfter(
            LocalDate date,
            Instant time) {
        return repository.findAllByWorkDateAndCheckInAfter(date, time);
    }

    // کلیه سوابق ورود قبل از ساعت مشخص در بازه زمانی
    @Transactional(readOnly = true)
    public List<AttendanceRecord> findAllByWorkDateBetweenAndCheckInBefore(
            LocalDate startDate,
            LocalDate endDate,
            Instant time) {
        return repository
                .findAllByWorkDateBetweenAndCheckInBefore(
                startDate, endDate, time);
    }

    // کلیه سوابق ورود بعد از ساعت مشخص در بازه زمانی
    @Transactional(readOnly = true)
    public List<AttendanceRecord> findAllByWorkDateBetweenAndCheckInAfter(
            LocalDate startDate,
            LocalDate endDate,
            Instant time) {
        return repository.findAllByWorkDateBetweenAndCheckInAfter(
                startDate, endDate, time);
    }

    // کلیه سوابق خروج قبل از ساعت مشخص در روز مشخص
    @Transactional(readOnly = true)
    public List<AttendanceRecord> findAllByWorkDateAndCheckOutBefore(
            LocalDate date,
            Instant time) {
        return repository.findAllByWorkDateAndCheckOutBefore(date, time);
    }

    // کلیه سوابق خروج بعد از ساعت مشخص در روز مشخص
    @Transactional(readOnly = true)
    public List<AttendanceRecord> findAllByWorkDateAndCheckOutAfter(
            LocalDate date,
            Instant time) {
        return repository.findAllByWorkDateAndCheckOutAfter(date, time);
    }

    // کلیه سوابق خروج قبل از ساعت مشخص در بازه زمانی
    @Transactional(readOnly = true)
    public List<AttendanceRecord> findAllByWorkDateBetweenAndCheckOutBefore(
            LocalDate startDate,
            LocalDate endDate,
            Instant time) {
        return repository.findAllByWorkDateBetweenAndCheckOutBefore(startDate, endDate, time);
    }

    // کلیه سوابق خروج بعد از ساعت مشخص در بازه زمانی
    @Transactional(readOnly = true)
    public List<AttendanceRecord> findAllByWorkDateBetweenAndCheckOutAfter(
            LocalDate startDate,
            LocalDate endDate,
            Instant time) {
        return repository.findAllByWorkDateBetweenAndCheckOutAfter(startDate, endDate, time);
    }

    // ====================== جست‌وجو بر اساس کارمند ======================

    // کلیه سوابق تردد یک کارمند روز مشخص
    @Transactional(readOnly = true)
    public List<AttendanceRecord> findAllByEmployeeIdAndWorkDate(
            UUID employeeId,
            LocalDate date) {
        return repository.findAllByEmployeeIdAndWorkDate(employeeId, date);
    }

    // کلیه سوابق تردد یک کارمند بازه زمانی هدف
    @Transactional(readOnly = true)
    public List<AttendanceRecord> findAllByEmployeeIdAndWorkDateBetween(
            UUID employeeId,
            LocalDate startDate,
            LocalDate endDate) {
        return repository.findAllByEmployeeIdAndWorkDateBetween(employeeId, startDate, endDate);
    }

    // دریافت سوابق تردد یک کارمند به ترتیب تاریخ
    @Transactional(readOnly = true)
    public List<AttendanceRecord> findAllByEmployeeIdOrderByWorkDateDesc(UUID employeeId) {
        return repository.findAllByEmployeeIdOrderByWorkDateDesc(employeeId);
    }

    // بررسی وجود سابقه تردد یک کارمند در روز مشخص
    @Transactional(readOnly = true)
    public boolean existsByEmployeeIdAndWorkDate(
            UUID employeeId,
            LocalDate date) {
        return repository.existsByEmployeeIdAndWorkDate(employeeId, date);
    }

    // ====================== جست‌وجوی زمان ورود و خروج کارمند ======================

    // کلیه سوابق ورود یک کارمند قبل از ساعت مشخص در روز مشخص
    @Transactional(readOnly = true)
    public List<AttendanceRecord> findAllByEmployeeIdAndWorkDateAndCheckInBefore(
            UUID employeeId,
            LocalDate date,
            Instant time) {
        return repository
                .findAllByEmployeeIdAndWorkDateAndCheckInBefore(
                employeeId, date, time);
    }

    // کلیه سوابق ورود یک کارمند بعد از ساعت مشخص در روز مشخص
    @Transactional(readOnly = true)
    public List<AttendanceRecord> findAllByEmployeeIdAndWorkDateAndCheckInAfter(
            UUID employeeId,
            LocalDate date,
            Instant time) {
        return repository
                .findAllByEmployeeIdAndWorkDateAndCheckInAfter(
                employeeId, date, time);
    }

    // کلیه سوابق ورود یک کارمند قبل از ساعت مشخص در بازه زمانی
    @Transactional(readOnly = true)
    public List<AttendanceRecord> findAllByEmployeeIdAndWorkDateBetweenAndCheckInBefore(
            UUID employeeId,
            LocalDate startDate,
            LocalDate endDate,
            Instant time) {
        return repository
                .findAllByEmployeeIdAndWorkDateBetweenAndCheckInBefore(
                employeeId, startDate, endDate, time);
    }

    // کلیه سوابق ورود یک کارمند بعد از ساعت مشخص در بازه زمانی
    @Transactional(readOnly = true)
    public List<AttendanceRecord> findAllByEmployeeIdAndWorkDateBetweenAndCheckInAfter(
            UUID employeeId,
            LocalDate startDate,
            LocalDate endDate,
            Instant time) {
        return repository
                .findAllByEmployeeIdAndWorkDateBetweenAndCheckInAfter(
                employeeId, startDate, endDate, time);
    }

    // کلیه سوابق خروج یک کارمند قبل از ساعت مشخص در روز مشخص
    @Transactional(readOnly = true)
    public List<AttendanceRecord> findAllByEmployeeIdAndWorkDateAndCheckOutBefore(
            UUID employeeId,
            LocalDate date,
            Instant time) {
        return repository.findAllByEmployeeIdAndWorkDateAndCheckOutBefore(employeeId, date, time);
    }

    // کلیه سوابق خروج یک کارمند بعد از ساعت مشخص در روز مشخص
    @Transactional(readOnly = true)
    public List<AttendanceRecord> findAllByEmployeeIdAndWorkDateAndCheckOutAfter(
            UUID employeeId,
            LocalDate date,
            Instant time) {
        return repository.findAllByEmployeeIdAndWorkDateAndCheckOutAfter(employeeId, date, time);
    }

    // کلیه سوابق خروج یک کارمند قبل از ساعت مشخص در بازه زمانی
    @Transactional(readOnly = true)
    public List<AttendanceRecord> findAllByEmployeeIdAndWorkDateBetweenAndCheckOutBefore(
            UUID employeeId,
            LocalDate startDate,
            LocalDate endDate,
            Instant time) {
        return repository
                .findAllByEmployeeIdAndWorkDateBetweenAndCheckOutBefore(
                employeeId, startDate, endDate, time);
    }

    // کلیه سوابق خروج یک کارمند بعد از ساعت مشخص در بازه زمانی
    @Transactional(readOnly = true)
    public List<AttendanceRecord> findAllByEmployeeIdAndWorkDateBetweenAndCheckOutAfter(
            UUID employeeId,
            LocalDate startDate,
            LocalDate endDate,
            Instant time) {
        return repository
                .findAllByEmployeeIdAndWorkDateBetweenAndCheckOutAfter(
                        employeeId, startDate, endDate, time);
    }

    // ====================== جست‌وجو بر اساس وضعیت حضور و غیاب ======================

    // دریافت سوابق تردد بر اساس وضعیت حضور و غیاب کارکنان
    @Transactional(readOnly = true)
    public List<AttendanceRecord> findAllByStatus(AttendanceStatus status) {
        return repository.findAllByStatus(status);
    }

    // دریافت سوابق تردد بر اساس وضعیت حضور و غیاب یک کارمند
    @Transactional(readOnly = true)
    public List<AttendanceRecord> findAllByEmployeeIdAndStatus(
            UUID employeeId,
            AttendanceStatus status) {
        return repository.findAllByEmployeeIdAndStatus(employeeId, status);
    }

    // دریافت سوابق تردد بر اساس وضعیت و تاریخ مشخص
    @Transactional(readOnly = true)
    public List<AttendanceRecord> findAllByStatusAndWorkDate(
            AttendanceStatus status,
            LocalDate date) {
        return repository.findAllByStatusAndWorkDate(status, date);
    }

    // دریافت سوابق تردد بر اساس وضعیت در بازه زمانی مشخص
    @Transactional(readOnly = true)
    public List<AttendanceRecord> findAllByStatusAndWorkDateBetween(
            AttendanceStatus status,
            LocalDate startDate,
            LocalDate endDate) {
        return repository.findAllByStatusAndWorkDateBetween(status, startDate, endDate);
    }

    // ====================== جست‌وجو بر اساس تخصیص شیفت ======================

    // دریافت سوابق تردد بدون تخصیص شیفت
    @Transactional(readOnly = true)
    public List<AttendanceRecord> findAllByShiftAssignmentIsNull() {
        return repository.findAllByShiftAssignmentIsNull();
    }

    // دریافت سوابق تردد یک تخصیص شیفت مشخص
    @Transactional(readOnly = true)
    public List<AttendanceRecord> findAllByShiftAssignmentId(UUID shiftAssignmentId) {
        return repository.findAllByShiftAssignmentId(shiftAssignmentId);
    }

    // دریافت سوابق تردد یک کارمند با تخصیص شیفت مشخص
    @Transactional(readOnly = true)
    public List<AttendanceRecord> findAllByEmployeeIdAndShiftAssignmentId(
            UUID employeeId,
            UUID shiftAssignmentId) {
        return repository.findAllByEmployeeIdAndShiftAssignmentId(employeeId, shiftAssignmentId);
    }

    // دریافت سوابق تردد یک کارمند بدون تخصیص شیفت
    @Transactional(readOnly = true)
    public List<AttendanceRecord> findAllByEmployeeIdAndShiftAssignmentIsNull(UUID employeeId) {
        return repository.findAllByEmployeeIdAndShiftAssignmentIsNull(employeeId);
    }

    // ====================== جست‌وجو بر اساس تأخیر و اضافه‌کاری ======================

    // دریافت سوابق تردد دارای تأخیر
    @Transactional(readOnly = true)
    public List<AttendanceRecord> findAllByLateMinutesGreaterThan(Integer minutes) {
        return repository.findAllByLateMinutesGreaterThan(minutes);
    }

    // دریافت سوابق تردد دارای تأخیر در بازه زمانی مشخص
    @Transactional(readOnly = true)
    public List<AttendanceRecord> findAllByWorkDateBetweenAndLateMinutesGreaterThan(
            LocalDate startDate,
            LocalDate endDate,
            Integer minutes) {
        return repository.findAllByWorkDateBetweenAndLateMinutesGreaterThan(startDate, endDate, minutes);
    }

    // دریافت سوابق تردد دارای تأخیر یک کارمند
    @Transactional(readOnly = true)
    public List<AttendanceRecord> findAllByEmployeeIdAndLateMinutesGreaterThan(
            UUID employeeId,
            Integer minutes) {
        return repository.findAllByEmployeeIdAndLateMinutesGreaterThan(employeeId, minutes);
    }

    // دریافت سوابق تردد دارای اضافه‌کاری
    @Transactional(readOnly = true)
    public List<AttendanceRecord> findAllByOvertimeMinutesGreaterThan(Integer minutes) {
        return repository.findAllByOvertimeMinutesGreaterThan(minutes);
    }

    // دریافت سوابق تردد دارای اضافه‌کاری در بازه زمانی مشخص
    @Transactional(readOnly = true)
    public List<AttendanceRecord> findAllByWorkDateBetweenAndOvertimeMinutesGreaterThan(
            LocalDate startDate,
            LocalDate endDate,
            Integer minutes) {
        return repository.findAllByWorkDateBetweenAndOvertimeMinutesGreaterThan(startDate, endDate, minutes);
    }

    // دریافت سوابق تردد دارای اضافه‌کاری یک کارمند
    @Transactional(readOnly = true)
    public List<AttendanceRecord> findAllByEmployeeIdAndOvertimeMinutesGreaterThan(
            UUID employeeId,
            Integer minutes) {
        return repository.findAllByEmployeeIdAndOvertimeMinutesGreaterThan(employeeId, minutes);
    }

    // ====================== شناسایی سوابق تردد ناقص ======================

    // دریافت سوابق تردد فاقد زمان ورود
    @Transactional(readOnly = true)
    public List<AttendanceRecord> findAllByCheckInIsNull() {
        return repository.findAllByCheckInIsNull();
    }

    // دریافت سوابق تردد فاقد زمان ورود در بازه زمانی مشخص
    @Transactional(readOnly = true)
    public List<AttendanceRecord> findAllByWorkDateBetweenAndCheckInIsNull(
            LocalDate startDate,
            LocalDate endDate) {
        return repository.findAllByWorkDateBetweenAndCheckInIsNull(startDate, endDate);
    }

    // دریافت سوابق تردد فاقد زمان خروج
    @Transactional(readOnly = true)
    public List<AttendanceRecord> findAllByCheckOutIsNull() {
        return repository.findAllByCheckOutIsNull();
    }

    // دریافت سوابق تردد فاقد زمان خروج در بازه زمانی مشخص
    @Transactional(readOnly = true)
    public List<AttendanceRecord> findAllByWorkDateBetweenAndCheckOutIsNull(
            LocalDate startDate,
            LocalDate endDate) {
        return repository.findAllByWorkDateBetweenAndCheckOutIsNull(startDate, endDate);
    }

}
