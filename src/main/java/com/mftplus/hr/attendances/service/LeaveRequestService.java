package com.mftplus.hr.attendances.service;

import com.mftplus.hr.attendances.dto.LeaveRequest.LeaveRequestPatchRequest;
import com.mftplus.hr.attendances.dto.LeaveRequest.LeaveRequestRequest;
import com.mftplus.hr.attendances.dto.LeaveRequest.LeaveRequestResponse;
import com.mftplus.hr.attendances.enums.LeaveStatus;
import com.mftplus.hr.attendances.enums.LeaveType;
import com.mftplus.hr.attendances.exception.LeaveRequestNotFoundException;
import com.mftplus.hr.attendances.model.Holiday;
import com.mftplus.hr.attendances.model.LeaveRequest;
import com.mftplus.hr.attendances.repository.HolidayRepository;
import com.mftplus.hr.attendances.repository.LeaveRequestRepository;
import com.mftplus.hr.core.dto.PageResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

/**
 * سرویس مدیریت مرخصیها ({@link LeaveRequest}).
 *
 * <p>این کلاس عملیات مدیریتی مربوط به درخواست‌های مرخصی کارکنان را انجام می‌دهد.
 * این کلاس بدون حالت (stateless) است و عملیات
 * دیتابیس را به {@link LeaveRequestRepository} می‌سپارد.
 *
 * <p>مدیریت تراکنش:
 * <ul>
 *   <li>همه متدها به‌صورت پیش‌فرض تراکنشی هستند ({@code @Transactional} روی کلاس).</li>
 *   <li>متدهایی که فقط می‌خوانند و داده‌ای تغییر نمی‌دهند با
 *       {@code @Transactional(readOnly = true)} علامت‌گذاری شده‌اند.</li>
 * </ul>
 *
 * @author siyavash-afeilyzadeh
 * @since 1.0.0
 * @see LeaveRequestRepository
 * @see LeaveRequest
 */
@Service
@Transactional
public class LeaveRequestService {

    // region زیرساخت

    private final LeaveRequestRepository repository;

    public LeaveRequestService(LeaveRequestRepository repository) {
        this.repository = repository;
    }

    // endregion

    // region عملیات CRUD

    public LeaveRequestResponse create(LeaveRequestRequest request) {

        LeaveRequest leaveRequest = new LeaveRequest(
                request.startDate(),
                request.endDate(),
                request.reason(),
                request.employeeId(),
                request.approvedByUserId(),
                request.type(),
                request.status()
        );

        return LeaveRequestResponse.from(
                repository.saveAndFlush(leaveRequest)
        );
    }

    public List<LeaveRequest> saveAll(Iterable<LeaveRequest> leaveRequests) {
        return repository.saveAll(leaveRequests);
    }

    public LeaveRequestResponse update(UUID id, LeaveRequestRequest request) {

        LeaveRequest leaveRequest = getLeaveRequest(id);

        leaveRequest.setStartDate(request.startDate());
        leaveRequest.setEndDate(request.endDate());
        leaveRequest.setReason(request.reason());
        leaveRequest.setEmployeeId(request.employeeId());
        leaveRequest.setType(request.type());
        leaveRequest.setStatus(request.status());

        return LeaveRequestResponse.from(
                repository.saveAndFlush(leaveRequest)
        );
    }

    public List<LeaveRequest> updateAll(Iterable<LeaveRequest> leaveRequests) {
        return repository.saveAll(leaveRequests);
    }

    public LeaveRequestResponse patch(UUID id, LeaveRequestPatchRequest request) {

        LeaveRequest leaveRequest = getLeaveRequest(id);

        if(request.startDate() != null) {
            leaveRequest.setStartDate(request.startDate());
        }
        if(request.endDate() != null) {
            leaveRequest.setEndDate(request.endDate());
        }
        if(request.reason() != null) {
            leaveRequest.setReason(request.reason());
        }
        if(request.employeeId() != null) {
            leaveRequest.setEmployeeId(request.employeeId());
        }
        if(request.type() != null) {
            leaveRequest.setType(request.type());
        }
        if(request.status() != null) {
            leaveRequest.setStatus(request.status());
        }

        return LeaveRequestResponse.from(
                repository.saveAndFlush(leaveRequest)
        );
    }

    public void delete(UUID id) {
        repository.deleteById(id);
    }

    public void deleteAllById(Iterable<UUID> ids) {
        repository.deleteAllById(ids);
    }

    @Transactional(readOnly = true)
    public LeaveRequestResponse findById(UUID id) {
        return LeaveRequestResponse.from(getLeaveRequest(id));
    }

    @Transactional(readOnly = true)
    public PageResponse<LeaveRequestResponse> findAll(int page, int size) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("id").ascending()
        );

        Page<LeaveRequest> records = repository.findAll(pageable);

        return PageResponse.from(
                records.map(LeaveRequestResponse::from)
        );
    }

    // endregion

    // region جست‌وجو بر اساس کارمند

    @Transactional(readOnly = true)
    public List<LeaveRequest> findAllByEmployeeId(UUID employeeId) {
        return repository.findAllByEmployeeId(employeeId);
    }

    @Transactional(readOnly = true)
    public List<LeaveRequest> findAllByEmployeeIdAndStatus(
            UUID employeeId,
            LeaveStatus status) {
        return repository.findAllByEmployeeIdAndStatus(employeeId, status);
    }

    @Transactional(readOnly = true)
    public List<LeaveRequest> findAllByEmployeeIdAndType(
            UUID employeeId,
            LeaveType type) {
        return repository.findAllByEmployeeIdAndType(employeeId, type);
    }

    // endregion

    // region جست‌وجو بر اساس وضعیت و نوع مرخصی

    @Transactional(readOnly = true)
    public List<LeaveRequest> findAllByStatus(LeaveStatus status) {
        return repository.findAllByStatus(status);
    }

    @Transactional(readOnly = true)
    public List<LeaveRequest> findAllByType(LeaveType type) {
        return repository.findAllByType(type);
    }

    @Transactional(readOnly = true)
    public List<LeaveRequest> findAllByStatusAndType(
            LeaveStatus status,
            LeaveType type) {
        return repository.findAllByStatusAndType(status, type);
    }

    // endregion

    // region جست‌وجو بر اساس بازه زمانی

    @Transactional(readOnly = true)
    public List<LeaveRequest> findAllByStartDateBetween(
            LocalDate startDate,
            LocalDate endDate) {
        return repository.findAllByStartDateBetween(startDate, endDate);
    }

    @Transactional(readOnly = true)
    public List<LeaveRequest> findAllByEmployeeIdAndStartDateBetween(
            UUID employeeId,
            LocalDate startDate,
            LocalDate endDate) {
        return repository.findAllByEmployeeIdAndStartDateBetween(employeeId, startDate, endDate);
    }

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

    // endregion

    // region جست‌وجو بر اساس هم‌پوشانی بازه مرخصی

    @Transactional(readOnly = true)
    public List<LeaveRequest> findAllByStartDateLessThanEqualAndEndDateGreaterThanEqual(
            LocalDate endDate,
            LocalDate startDate) {
        return repository
                .findAllByStartDateLessThanEqualAndEndDateGreaterThanEqual(
                        endDate, startDate);
    }

    @Transactional(readOnly = true)
    public List<LeaveRequest> findAllByEmployeeIdAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
            UUID employeeId,
            LocalDate endDate,
            LocalDate startDate) {
        return repository
                .findAllByEmployeeIdAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
                        employeeId, endDate, startDate);
    }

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

    // endregion

    // region بررسی وجود درخواست مرخصی

    @Transactional(readOnly = true)
    public boolean existsByEmployeeIdAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
            UUID employeeId,
            LocalDate endDate,
            LocalDate startDate) {
        return repository
                .existsByEmployeeIdAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
                        employeeId, endDate, startDate);
    }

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

    // endregion

    // region جست‌وجو بر اساس تأییدکننده

    @Transactional(readOnly = true)
    public List<LeaveRequest> findAllByApprovedByUserId(UUID userId) {
        return repository.findAllByApprovedByUserId(userId);
    }

    @Transactional(readOnly = true)
    public List<LeaveRequest> findAllByApprovedByUserIdAndStatus(
            UUID userId,
            LeaveStatus status) {
        return repository.findAllByApprovedByUserIdAndStatus(userId, status);
    }

    // endregion

    // region مرتب‌سازی درخواست‌های مرخصی

    @Transactional(readOnly = true)
    public List<LeaveRequest> findAllByEmployeeIdOrderByStartDateDesc(UUID employeeId) {
        return repository.findAllByEmployeeIdOrderByStartDateDesc(employeeId);
    }

    @Transactional(readOnly = true)
    public List<LeaveRequest> findAllByOrderByStartDateDesc() {
        return repository.findAllByOrderByStartDateDesc();
    }

    // endregion

    // region PRIVATE HELPER METHODS

    private LeaveRequest getLeaveRequest(UUID id) {

        return repository.findById(id)
                .orElseThrow(
                        () -> new LeaveRequestNotFoundException(id)
                );
    }

    // endregion
}