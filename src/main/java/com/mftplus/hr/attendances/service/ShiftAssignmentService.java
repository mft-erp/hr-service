package com.mftplus.hr.attendances.service;

import com.mftplus.hr.attendances.exception.ShiftAssignmentNotFoundException;
import com.mftplus.hr.attendances.model.ShiftAssignment;
import com.mftplus.hr.attendances.repository.ShiftAssignmentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

/**
 * این کلاس عملیات مدیریتی مربوط به تخصیص شیفت‌های کاری را انجام می‌دهد.
 * شامل تخصیص شیفت به کارکنان بر اساس تاریخ کاری و بازیابی اطلاعات تخصیص‌ها است.
 * Note: @Transactional(readOnly = true) -->
 *  * برای متدهایی که فقط اطلاعات رو از دیتابیس می‌خونن و هیچ تغییری در داده‌ها ایجاد نمی‌کنن
 */
@Service
@Transactional
public class ShiftAssignmentService {

    // ====================== فیلدهای داخلی ======================

    // مخزن دسترسی و مدیریت اطلاعات تخصیص شیفت‌ها
    private final ShiftAssignmentRepository repository;

    // ====================== سازنده کلاس ======================

    // مقداردهی مخزن اطلاعات تخصیص شیفت‌ها
    public ShiftAssignmentService(ShiftAssignmentRepository repository) {
        this.repository = repository;
    }

    // ====================== عملیات CRUD ======================

    // ثبت اطلاعات تخصیص شیفت
    public void save(ShiftAssignment shiftAssignment){
        repository.save(shiftAssignment);
    }

    // ویرایش اطلاعات تخصیص شیفت
    public void update(ShiftAssignment shiftAssignment){
        repository.save(shiftAssignment);
    }

    // حذف تخصیص شیفت بر اساس شناسه
    public void delete(UUID id){
        repository.deleteById(id);
    }

    // جست‌وجوی تخصیص شیفت بر اساس شناسه
    @Transactional(readOnly = true)
    public ShiftAssignment findById(UUID id) {
        return repository.findById(id).orElseThrow(
                () -> new ShiftAssignmentNotFoundException(id)
        );
    }

    // جست‌وجوی کل تخصیص شیفت ها
    @Transactional(readOnly = true)
    public List<ShiftAssignment> findAll() {
        return repository.findAll();
    }

    // ====================== جست‌وجو بر اساس کارمند ======================

    // دریافت تخصیص‌های یک کارمند
    @Transactional(readOnly = true)
    public List<ShiftAssignment> findAllByEmployeeId(UUID employeeId){
        return repository.findAllByEmployeeId(employeeId);
    }

    // دریافت تخصیص‌های یک کارمند در بازه زمانی
    @Transactional(readOnly = true)
    public List<ShiftAssignment> findAllByEmployeeIdAndWorkDateBetween(
            UUID employeeId,
            LocalDate startDate,
            LocalDate endDate) {
        return repository.findAllByEmployeeIdAndWorkDateBetween(employeeId, startDate, endDate);
    }

    // دریافت تخصیص‌های یک کارمند در یک تاریخ
    @Transactional(readOnly = true)
    public List<ShiftAssignment> findAllByEmployeeIdAndWorkDate(
            UUID employeeId,
            LocalDate workDate) {
        return repository.findAllByEmployeeIdAndWorkDate(employeeId, workDate);
    }

    // ====================== جست‌وجو بر اساس تاریخ ======================

    // دریافت تخصیص‌های یک روز کاری
    @Transactional(readOnly = true)
    public List<ShiftAssignment> findAllByWorkDate(LocalDate workDate) {
        return repository.findAllByWorkDate(workDate);
    }

    // دریافت تخصیص‌ها در بازه زمانی
    @Transactional(readOnly = true)
    public List<ShiftAssignment> findAllByWorkDateBetween(
            LocalDate startDate,
            LocalDate endDate) {
        return repository.findAllByWorkDateBetween(startDate, endDate);
    }

    // ====================== جست‌وجو بر اساس شیفت ======================

    // دریافت تخصیص‌های یک شیفت
    @Transactional(readOnly = true)
    public List<ShiftAssignment> findAllByShiftId(UUID shiftId) {
        return repository.findAllByShiftId(shiftId);
    }

    // دریافت تخصیص‌های یک شیفت در تاریخ مشخص
    @Transactional(readOnly = true)
    public List<ShiftAssignment> findAllByShiftIdAndWorkDate(
            UUID shiftId,
            LocalDate workDate) {
        return repository.findAllByShiftIdAndWorkDate(shiftId, workDate);
    }

    // ====================== بررسی وجود تخصیص ======================

    // بررسی تخصیص شیفت به کارمند در تاریخ مشخص
    @Transactional(readOnly = true)
    public boolean existsByEmployeeIdAndWorkDate(
            UUID employeeId,
            LocalDate workDate) {
        return repository.existsByEmployeeIdAndWorkDate(employeeId, workDate);
    }

    // بررسی تخصیص شیفت به کارمند در تاریخ و شیفت مشخص
    @Transactional(readOnly = true)
    public boolean existsByEmployeeIdAndWorkDateAndShiftId(
            UUID employeeId,
            LocalDate workDate,
            UUID shiftId) {
        return repository.existsByEmployeeIdAndWorkDateAndShiftId(employeeId, workDate, shiftId);
    }

    // ====================== جست‌وجو بر اساس حضور و غیاب ======================

    // دریافت تخصیص‌های دارای سابقه حضور و غیاب
    @Transactional(readOnly = true)
    public List<ShiftAssignment> findAllByAttendanceRecordIsNotNull() {
        return repository.findAllByAttendanceRecordIsNotNull();
    }

    // دریافت تخصیص‌های فاقد سابقه حضور و غیاب
    @Transactional(readOnly = true)
    public List<ShiftAssignment> findAllByAttendanceRecordIsNull() {
        return repository.findAllByAttendanceRecordIsNull();
    }
}
