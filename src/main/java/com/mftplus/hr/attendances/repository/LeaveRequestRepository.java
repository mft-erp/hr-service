package com.mftplus.hr.attendances.repository;

import com.mftplus.hr.attendances.enums.LeaveStatus;
import com.mftplus.hr.attendances.enums.LeaveType;
import com.mftplus.hr.attendances.model.LeaveRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

/**
 * مخزن دسترسی و مدیریت درخواست‌های مرخصی کارکنان.
 */
@Repository
public interface LeaveRequestRepository extends JpaRepository<LeaveRequest, UUID> {

    // ====================== جست‌وجو بر اساس کارمند ======================

    // دریافت کلیه درخواست‌های مرخصی یک کارمند
    List<LeaveRequest> findAllByEmployeeId(UUID employeeId);

    // دریافت درخواست‌های مرخصی یک کارمند بر اساس وضعیت
    List<LeaveRequest> findAllByEmployeeIdAndStatus(
            UUID employeeId,
            LeaveStatus status);

    // دریافت درخواست‌های مرخصی یک کارمند بر اساس نوع مرخصی
    List<LeaveRequest> findAllByEmployeeIdAndType(
            UUID employeeId,
            LeaveType type);

    // ====================== جست‌وجو بر اساس وضعیت و نوع مرخصی ======================

    // دریافت درخواست‌های مرخصی بر اساس وضعیت
    List<LeaveRequest> findAllByStatus(LeaveStatus status);

    // دریافت درخواست‌های مرخصی بر اساس نوع مرخصی
    List<LeaveRequest> findAllByType(LeaveType type);

    // دریافت درخواست‌های مرخصی بر اساس وضعیت و نوع مرخصی
    List<LeaveRequest> findAllByStatusAndType(
            LeaveStatus status,
            LeaveType type);

    // ====================== جست‌وجو بر اساس بازه زمانی ======================

    // دریافت درخواست‌های مرخصی بر اساس تاریخ شروع در بازه مشخص
    List<LeaveRequest> findAllByStartDateBetween(
            LocalDate startDate,
            LocalDate endDate);

    // دریافت درخواست‌های مرخصی یک کارمند بر اساس تاریخ شروع در بازه مشخص
    List<LeaveRequest> findAllByEmployeeIdAndStartDateBetween(
            UUID employeeId,
            LocalDate startDate,
            LocalDate endDate);

    // دریافت درخواست‌های مرخصی یک کارمند بر اساس وضعیت در بازه زمانی مشخص
    List<LeaveRequest> findAllByEmployeeIdAndStatusAndStartDateBetween(
            UUID employeeId,
            LeaveStatus status,
            LocalDate startDate,
            LocalDate endDate);

    // ====================== جست‌وجو بر اساس هم‌پوشانی بازه مرخصی ======================

    // دریافت درخواست‌های مرخصی دارای هم‌پوشانی با بازه زمانی مشخص
    List<LeaveRequest> findAllByStartDateLessThanEqualAndEndDateGreaterThanEqual(
            LocalDate endDate,
            LocalDate startDate);

    // دریافت درخواست‌های مرخصی یک کارمند دارای هم‌پوشانی با بازه زمانی مشخص
    List<LeaveRequest> findAllByEmployeeIdAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
            UUID employeeId,
            LocalDate endDate,
            LocalDate startDate);

    // دریافت درخواست‌های مرخصی یک کارمند بر اساس وضعیت و هم‌پوشانی بازه زمانی
    List<LeaveRequest> findAllByEmployeeIdAndStatusAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
            UUID employeeId,
            LeaveStatus status,
            LocalDate endDate,
            LocalDate startDate);

    // ====================== بررسی وجود درخواست مرخصی ======================

    // بررسی وجود درخواست مرخصی یک کارمند در بازه زمانی مشخص
    boolean existsByEmployeeIdAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
            UUID employeeId,
            LocalDate endDate,
            LocalDate startDate);

    // بررسی وجود درخواست مرخصی یک کارمند بر اساس وضعیت در بازه زمانی مشخص
    boolean existsByEmployeeIdAndStatusAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
            UUID employeeId,
            LeaveStatus status,
            LocalDate endDate,
            LocalDate startDate);

    // ====================== جست‌وجو بر اساس تأییدکننده ======================

    // دریافت درخواست‌های بررسی‌شده توسط کاربر مشخص
    List<LeaveRequest> findAllByApprovedByUserId(UUID userId);

    // دریافت درخواست‌های مرخصی بر اساس تأییدکننده و وضعیت
    List<LeaveRequest> findAllByApprovedByUserIdAndStatus(
            UUID userId,
            LeaveStatus status);

    // ====================== مرتب‌سازی درخواست‌های مرخصی ======================

    // دریافت درخواست‌های مرخصی یک کارمند به ترتیب تاریخ شروع
    List<LeaveRequest> findAllByEmployeeIdOrderByStartDateDesc(UUID employeeId);

    // دریافت درخواست‌های مرخصی به ترتیب تاریخ شروع
    List<LeaveRequest> findAllByOrderByStartDateDesc();
}
