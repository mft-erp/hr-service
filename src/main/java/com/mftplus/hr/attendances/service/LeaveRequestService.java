package com.mftplus.hr.attendances.service;

import com.mftplus.hr.attendances.enums.LeaveStatus;
import com.mftplus.hr.attendances.enums.LeaveType;
import com.mftplus.hr.attendances.exception.LeaveRequestNotFoundException;
import com.mftplus.hr.attendances.model.LeaveRequest;
import com.mftplus.hr.attendances.repository.LeaveRequestRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

/**
 * این کلاس عملیات مدیریتی مربوط به درخواست‌های مرخصی کارکنان را انجام می‌دهد.
 * شامل ثبت، ویرایش، حذف و بازیابی درخواست‌ها، بازه زمانی مرخصی، نوع درخواست و وضعیت بررسی آن‌ها است.
 * همچنین مسئول مدیریت اطلاعات مربوط به تأییدکننده و علت درخواست مرخصی است.
 * Note: @Transactional(readOnly = true) -->
 * برای متدهایی که فقط اطلاعات رو از دیتابیس می‌خونن و هیچ تغییری در داده‌ها ایجاد نمی‌کنن
 */
@Service
@Transactional
public class LeaveRequestService {

    // ====================== فیلدهای داخلی ======================

    // مخزن دسترسی و مدیریت اطلاعات درخواست‌های مرخصی کارکنان
    private final LeaveRequestRepository repository;

    // ====================== سازنده کلاس ======================

    public LeaveRequestService(LeaveRequestRepository repository) {
        this.repository = repository;
    }

    // ====================== عملیات CRUD ======================

    // ثبت اطلاعات درخواست‌های مرخصی کارکنان
    public void save(LeaveRequest leaveRequest) {
        repository.save(leaveRequest);
    }

    // ویرایش اطلاعات درخواست‌های مرخصی کارکنان
    public void update(LeaveRequest leaveRequest) {
        repository.save(leaveRequest);
    }

    // حذف درخواست‌های مرخصی کارکنان بر اساس شناسه
    public void delete(UUID id) {
        repository.deleteById(id);
    }

    // جست‌وجوی درخواست مرخصی کارکنان بر اساس شناسه
    @Transactional(readOnly = true)
    public LeaveRequest findById(UUID id) {
        return repository.findById(id).orElseThrow(
                () -> new LeaveRequestNotFoundException(id)
        );
    }

    // جست‌وجوی کل درخواست‌های مرخصی کارکنان
    @Transactional(readOnly = true)
    public List<LeaveRequest> findAll() {
        return repository.findAll();
    }

    // ====================== جست‌وجو بر اساس کارمند ======================

    // دریافت کلیه درخواست‌های مرخصی یک کارمند
    @Transactional(readOnly = true)
    public List<LeaveRequest> findAllByEmployeeId(UUID employeeId) {
        return repository.findAllByEmployeeId(employeeId);
    }

    // دریافت درخواست‌های مرخصی یک کارمند بر اساس وضعیت
    @Transactional(readOnly = true)
    public List<LeaveRequest> findAllByEmployeeIdAndStatus(
            UUID employeeId,
            LeaveStatus status) {
        return repository.findAllByEmployeeIdAndStatus(employeeId, status);
    }

    // دریافت درخواست‌های مرخصی یک کارمند بر اساس نوع مرخصی
    @Transactional(readOnly = true)
    public List<LeaveRequest> findAllByEmployeeIdAndType(
            UUID employeeId,
            LeaveType type) {
        return repository.findAllByEmployeeIdAndType(employeeId, type);
    }

    // ====================== جست‌وجو بر اساس وضعیت و نوع مرخصی ======================

    // دریافت درخواست‌های مرخصی بر اساس وضعیت
    @Transactional(readOnly = true)
    public List<LeaveRequest> findAllByStatus(LeaveStatus status) {
        return repository.findAllByStatus(status);
    }

    // دریافت درخواست‌های مرخصی بر اساس نوع مرخصی
    @Transactional(readOnly = true)
    public List<LeaveRequest> findAllByType(LeaveType type) {
        return repository.findAllByType(type);
    }

    // دریافت درخواست‌های مرخصی بر اساس وضعیت و نوع مرخصی
    @Transactional(readOnly = true)
    public List<LeaveRequest> findAllByStatusAndType(
            LeaveStatus status,
            LeaveType type) {
        return repository.findAllByStatusAndType(status, type);
    }

    // ====================== جست‌وجو بر اساس بازه زمانی ======================

    // دریافت درخواست‌های مرخصی بر اساس تاریخ شروع در بازه مشخص
    @Transactional(readOnly = true)
    public List<LeaveRequest> findAllByStartDateBetween(
            LocalDate startDate,
            LocalDate endDate) {
        return repository.findAllByStartDateBetween(startDate, endDate);
    }

    // دریافت درخواست‌های مرخصی یک کارمند بر اساس تاریخ شروع در بازه مشخص
    @Transactional(readOnly = true)
    public List<LeaveRequest> findAllByEmployeeIdAndStartDateBetween(
            UUID employeeId,
            LocalDate startDate,
            LocalDate endDate) {
        return repository.findAllByEmployeeIdAndStartDateBetween(employeeId, startDate, endDate);
    }

    // دریافت درخواست‌های مرخصی یک کارمند بر اساس وضعیت در بازه زمانی مشخص
    @Transactional(readOnly = true)
    public List<LeaveRequest> findAllByEmployeeIdAndStatusAndStartDateBetween(
            UUID employeeId,
            LeaveStatus status,
            LocalDate startDate,
            LocalDate endDate) {
        return repository
                .findAllByEmployeeIdAndStatusAndStartDateBetween(
                        employeeId, status, startDate, endDate);
    }

    // ====================== جست‌وجو بر اساس هم‌پوشانی بازه مرخصی ======================

    // دریافت درخواست‌های مرخصی دارای هم‌پوشانی با بازه زمانی مشخص
    @Transactional(readOnly = true)
    public List<LeaveRequest> findAllByStartDateLessThanEqualAndEndDateGreaterThanEqual(
            LocalDate endDate,
            LocalDate startDate) {
        return repository
                .findAllByStartDateLessThanEqualAndEndDateGreaterThanEqual(
                        endDate, startDate);
    }

    // دریافت درخواست‌های مرخصی یک کارمند دارای هم‌پوشانی با بازه زمانی مشخص
    @Transactional(readOnly = true)
    public List<LeaveRequest> findAllByEmployeeIdAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
            UUID employeeId,
            LocalDate endDate,
            LocalDate startDate) {
        return repository
                .findAllByEmployeeIdAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
                        employeeId, endDate, startDate);
    }

    // دریافت درخواست‌های مرخصی یک کارمند بر اساس وضعیت و هم‌پوشانی بازه زمانی
    @Transactional(readOnly = true)
    public List<LeaveRequest> findAllByEmployeeIdAndStatusAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
            UUID employeeId,
            LeaveStatus status,
            LocalDate endDate,
            LocalDate startDate) {
        return repository
                .findAllByEmployeeIdAndStatusAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
                        employeeId, status, endDate, startDate);
    }

    // ====================== بررسی وجود درخواست مرخصی ======================

    // بررسی وجود درخواست مرخصی یک کارمند در بازه زمانی مشخص
    @Transactional(readOnly = true)
    public boolean existsByEmployeeIdAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
            UUID employeeId,
            LocalDate endDate,
            LocalDate startDate) {
        return repository
                .existsByEmployeeIdAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
                        employeeId, endDate, startDate);
    }

    // بررسی وجود درخواست مرخصی یک کارمند بر اساس وضعیت در بازه زمانی مشخص
    @Transactional(readOnly = true)
    public boolean existsByEmployeeIdAndStatusAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
            UUID employeeId,
            LeaveStatus status,
            LocalDate endDate,
            LocalDate startDate) {
        return repository
                .existsByEmployeeIdAndStatusAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
                        employeeId, status, endDate, startDate);
    }

    // ====================== جست‌وجو بر اساس تأییدکننده ======================

    // دریافت درخواست‌های بررسی‌شده توسط کاربر مشخص
    @Transactional(readOnly = true)
    public List<LeaveRequest> findAllByApprovedByUserId(UUID userId) {
        return repository.findAllByApprovedByUserId(userId);
    }

    // دریافت درخواست‌های مرخصی بر اساس تأییدکننده و وضعیت
    @Transactional(readOnly = true)
    public List<LeaveRequest> findAllByApprovedByUserIdAndStatus(
            UUID userId,
            LeaveStatus status) {
        return repository.findAllByApprovedByUserIdAndStatus(userId, status);
    }

    // ====================== مرتب‌سازی درخواست‌های مرخصی ======================

    // دریافت درخواست‌های مرخصی یک کارمند به ترتیب تاریخ شروع
    @Transactional(readOnly = true)
    public List<LeaveRequest> findAllByEmployeeIdOrderByStartDateDesc(UUID employeeId) {
        return repository.findAllByEmployeeIdOrderByStartDateDesc(employeeId);
    }

    // دریافت درخواست‌های مرخصی به ترتیب تاریخ شروع
    @Transactional(readOnly = true)
    public List<LeaveRequest> findAllByOrderByStartDateDesc() {
        return repository.findAllByOrderByStartDateDesc();
    }

}