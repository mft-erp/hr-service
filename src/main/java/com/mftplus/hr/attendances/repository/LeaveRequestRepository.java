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
 * مخزن دسترسی و مدیریت درخواست‌های مرخصی کارکنان ({@link LeaveRequest}).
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
 * @see LeaveStatus
 * @see LeaveType
 * @since 1.0.0
 */
@Repository
public interface LeaveRequestRepository extends JpaRepository<LeaveRequest, UUID> {

    // region جست‌وجو بر اساس کارمند

    List<LeaveRequest> findAllByEmployeeId(UUID employeeId);

    List<LeaveRequest> findAllByEmployeeIdAndStatus(
            UUID employeeId,
            LeaveStatus status);

    List<LeaveRequest> findAllByEmployeeIdAndType(
            UUID employeeId,
            LeaveType type);

    // endregion

    // region جست‌وجو بر اساس وضعیت و نوع مرخصی

    List<LeaveRequest> findAllByStatus(LeaveStatus status);

    List<LeaveRequest> findAllByType(LeaveType type);

    List<LeaveRequest> findAllByStatusAndType(
            LeaveStatus status,
            LeaveType type);

    // endregion

    // region جست‌وجو بر اساس بازه زمانی

    List<LeaveRequest> findAllByStartDateBetween(
            LocalDate startDate,
            LocalDate endDate);

    List<LeaveRequest> findAllByEmployeeIdAndStartDateBetween(
            UUID employeeId,
            LocalDate startDate,
            LocalDate endDate);

    List<LeaveRequest> findAllByEmployeeIdAndStatusAndStartDateBetween(
            UUID employeeId,
            LeaveStatus status,
            LocalDate startDate,
            LocalDate endDate);

    // endregion

    // region جست‌وجو بر اساس هم‌پوشانی بازه مرخصی

    List<LeaveRequest> findAllByStartDateLessThanEqualAndEndDateGreaterThanEqual(
            LocalDate endDate,
            LocalDate startDate);

    List<LeaveRequest> findAllByEmployeeIdAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
            UUID employeeId,
            LocalDate endDate,
            LocalDate startDate);

    List<LeaveRequest> findAllByEmployeeIdAndStatusAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
            UUID employeeId,
            LeaveStatus status,
            LocalDate endDate,
            LocalDate startDate);

    // endregion

    // region بررسی وجود درخواست مرخصی

    boolean existsByEmployeeIdAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
            UUID employeeId,
            LocalDate endDate,
            LocalDate startDate);

    boolean existsByEmployeeIdAndStatusAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
            UUID employeeId,
            LeaveStatus status,
            LocalDate endDate,
            LocalDate startDate);

    // endregion

    // region جست‌وجو بر اساس تأییدکننده

    List<LeaveRequest> findAllByApprovedByUserId(UUID userId);

    List<LeaveRequest> findAllByApprovedByUserIdAndStatus(
            UUID userId,
            LeaveStatus status);

    // endregion

    // region مرتب‌سازی درخواست‌های مرخصی

    List<LeaveRequest> findAllByEmployeeIdOrderByStartDateDesc(UUID employeeId);

    List<LeaveRequest> findAllByOrderByStartDateDesc();

    List<LeaveRequest> id(UUID id);

    // endregion
}
