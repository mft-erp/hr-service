package com.mftplus.hr.attendances.repository;

import com.mftplus.hr.attendances.enums.LeaveStatus;
import com.mftplus.hr.attendances.enums.LeaveType;
import com.mftplus.hr.attendances.model.LeaveRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.UUID;

/**
 * مخزن دسترسی و مدیریت درخواست‌های مرخصی کارکنان.
 *
 * <p>امکان جست‌وجو و بازیابی درخواست‌های مرخصی را بر اساس کارمند،
 * وضعیت و نوع مرخصی، بازه زمانی، هم‌پوشانی بازه مرخصی و تأییدکننده
 * فراهم می‌کند.</p>
 *
 * @author siyavash-afeilyzadeh
 * @see LeaveRequest
 * @see LeaveStatus
 * @see LeaveType
 * @since 1.0.0
 */
@Repository
public interface LeaveRequestRepository extends JpaRepository<LeaveRequest, UUID> {

    // region جست‌وجو بر اساس کارمند

    Page<LeaveRequest> findAllByEmployeeId(
            UUID employeeId,
            Pageable pageable
    );

    Page<LeaveRequest> findAllByEmployeeIdAndStatus(
            UUID employeeId,
            LeaveStatus status,
            Pageable pageable
    );

    Page<LeaveRequest> findAllByEmployeeIdAndType(
            UUID employeeId,
            LeaveType type,
            Pageable pageable
    );

    // endregion

    // region جست‌وجو بر اساس وضعیت و نوع مرخصی

    Page<LeaveRequest> findAllByStatus(
            LeaveStatus status,
            Pageable pageable
    );

    Page<LeaveRequest> findAllByType(
            LeaveType type,
            Pageable pageable
    );

    Page<LeaveRequest> findAllByStatusAndType(
            LeaveStatus status,
            LeaveType type,
            Pageable pageable
    );

    // endregion

    // region جست‌وجو بر اساس بازه زمانی

    Page<LeaveRequest> findAllByStartDateBetween(
            LocalDate startDate,
            LocalDate endDate,
            Pageable pageable
    );

    Page<LeaveRequest> findAllByEmployeeIdAndStartDateBetween(
            UUID employeeId,
            LocalDate startDate,
            LocalDate endDate,
            Pageable pageable
    );

    Page<LeaveRequest> findAllByEmployeeIdAndStatusAndStartDateBetween(
            UUID employeeId,
            LeaveStatus status,
            LocalDate startDate,
            LocalDate endDate,
            Pageable pageable
    );

    // endregion

    // region جست‌وجو بر اساس هم‌پوشانی بازه مرخصی

    Page<LeaveRequest> findAllByStartDateLessThanEqualAndEndDateGreaterThanEqual(
            LocalDate endDate,
            LocalDate startDate,
            Pageable pageable
    );

    Page<LeaveRequest> findAllByEmployeeIdAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
            UUID employeeId,
            LocalDate endDate,
            LocalDate startDate,
            Pageable pageable
    );

    Page<LeaveRequest> findAllByEmployeeIdAndStatusAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
            UUID employeeId,
            LeaveStatus status,
            LocalDate endDate,
            LocalDate startDate,
            Pageable pageable
    );

    // endregion

    // region بررسی وجود درخواست مرخصی

    boolean existsByEmployeeIdAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
            UUID employeeId,
            LocalDate endDate,
            LocalDate startDate
    );

    boolean existsByEmployeeIdAndStatusAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
            UUID employeeId,
            LeaveStatus status,
            LocalDate endDate,
            LocalDate startDate
    );

    // endregion

    // region جست‌وجو بر اساس تأییدکننده

    Page<LeaveRequest> findAllByApprovedByUserId(
            UUID userId,
            Pageable pageable
    );

    Page<LeaveRequest> findAllByApprovedByUserIdAndStatus(
            UUID userId,
            LeaveStatus status,
            Pageable pageable
    );

    // endregion

    // region مرتب‌سازی درخواست‌های مرخصی

    Page<LeaveRequest> findAllByEmployeeIdOrderByStartDateDesc(
            UUID employeeId,
            Pageable pageable
    );

    Page<LeaveRequest> findAllByOrderByStartDateDesc(Pageable pageable);

    // endregion

}