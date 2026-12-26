package com.mftplus.hr.attendances.service;

import com.mftplus.hr.attendances.dto.request.LeaveRequestPatchRequest;
import com.mftplus.hr.attendances.dto.request.LeaveRequestRequest;
import com.mftplus.hr.attendances.dto.response.LeaveRequestResponse;
import com.mftplus.hr.attendances.enums.LeaveStatus;
import com.mftplus.hr.attendances.enums.LeaveType;
import com.mftplus.hr.attendances.exception.LeaveRequestNotFoundException;
import com.mftplus.hr.attendances.mapper.LeaveRequestMapper;
import com.mftplus.hr.attendances.model.LeaveRequest;
import com.mftplus.hr.attendances.repository.LeaveRequestRepository;
import com.mftplus.hr.core.dto.PageResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

/**
 * سرویس مدیریت درخواست‌های مرخصی.
 *
 * <p>عملیات ثبت، ویرایش، حذف و بازیابی درخواست‌های مرخصی را فراهم می‌کند.
 * مدیریت وضعیت و اعتبارسنجی‌های مرتبط با درخواست‌های مرخصی در این سرویس انجام می‌شود.</p>
 *
 * @author siyavash-afeilyzadeh
 * @see LeaveRequestRepository
 * @see LeaveRequestMapper
 * @see LeaveRequest
 * @since 1.0.0
 */
@Service
@Transactional
public class LeaveRequestService {

    // region زیرساخت

    private final LeaveRequestRepository repository;
    private final LeaveRequestMapper mapper;

    public LeaveRequestService(
            LeaveRequestRepository repository,
            LeaveRequestMapper mapper
    ) {
        this.repository = repository;
        this.mapper = mapper;
    }

    // endregion

    // region عملیات CRUD

    public LeaveRequestResponse create(LeaveRequestRequest request) {

        LeaveRequest leaveRequest = mapper.toEntity(request);

        return mapper.toDto(
                repository.saveAndFlush(leaveRequest)
        );
    }

    public List<LeaveRequestResponse> saveAll(
            Iterable<LeaveRequest> leaveRequests
    ) {
        return mapper.toResponseList(
                repository.saveAll(leaveRequests)
        );
    }

    public LeaveRequestResponse update(
            UUID id,
            LeaveRequestRequest request
    ) {

        LeaveRequest leaveRequest = getLeaveRequest(id);

        leaveRequest.setStartDate(request.startDate());
        leaveRequest.setEndDate(request.endDate());
        leaveRequest.setReason(request.reason());
        leaveRequest.setEmployeeId(request.employeeId());
        leaveRequest.setType(request.type());
        leaveRequest.setStatus(request.status());

        return mapper.toDto(
                repository.saveAndFlush(leaveRequest)
        );
    }

    public List<LeaveRequestResponse> updateAll(
            Iterable<LeaveRequest> leaveRequests
    ) {
        return mapper.toResponseList(
                repository.saveAll(leaveRequests)
        );
    }

    public LeaveRequestResponse patch(
            UUID id,
            LeaveRequestPatchRequest request
    ) {

        LeaveRequest leaveRequest = getLeaveRequest(id);

        mapper.updateEntity(request, leaveRequest);

        return mapper.toDto(
                repository.saveAndFlush(leaveRequest)
        );
    }

    public void delete(UUID id) {

        LeaveRequest leaveRequest = getLeaveRequest(id);

        leaveRequest.setDeleted(true);
        leaveRequest.setDeletedAt(Instant.now());
    }

    public void deleteAllById(Iterable<UUID> ids) {

        for(UUID id : ids) {

            LeaveRequest leaveRequest = getLeaveRequest(id);

            leaveRequest.setDeleted(true);
            leaveRequest.setDeletedAt(Instant.now());
        }
    }

    @Transactional(readOnly = true)
    public LeaveRequestResponse findById(UUID id) {
        return mapper.toDto(getLeaveRequest(id));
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
                records.map(mapper::toDto)
        );
    }

    // endregion

    // region جست‌وجو بر اساس کارمند

    @Transactional(readOnly = true)
    public PageResponse<LeaveRequestResponse> findAllByEmployeeId(
            UUID employeeId,
            int page,
            int size
    ) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("employee_id").ascending()
        );

        Page<LeaveRequest> leaveRequests = repository.findAllByEmployeeId(
                employeeId,
                pageable
        );

        return PageResponse.from(
                leaveRequests.map(mapper::toDto)
        );
    }

    @Transactional(readOnly = true)
    public PageResponse<LeaveRequestResponse> findAllByEmployeeIdAndStatus(
            UUID employeeId,
            LeaveStatus status,
            int page,
            int size
    ) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("employee_id").ascending()
        );

        Page<LeaveRequest> leaveRequests = repository.findAllByEmployeeIdAndStatus(
                employeeId,
                status,
                pageable
        );

        return PageResponse.from(
                leaveRequests.map(mapper::toDto)
        );
    }

    @Transactional(readOnly = true)
    public PageResponse<LeaveRequestResponse> findAllByEmployeeIdAndType(
            UUID employeeId,
            LeaveType type,
            int page,
            int size
    ) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("employee_id").ascending()
        );

        Page<LeaveRequest> leaveRequests = repository.findAllByEmployeeIdAndType(
                employeeId,
                type,
                pageable
        );

        return PageResponse.from(
                leaveRequests.map(mapper::toDto)
        );
    }

    // endregion

    // region جست‌وجو بر اساس وضعیت و نوع مرخصی

    @Transactional(readOnly = true)
    public PageResponse<LeaveRequestResponse> findAllByStatus(
            LeaveStatus status,
            int page,
            int size
    ) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("status").ascending()
        );

        Page<LeaveRequest> leaveRequests = repository.findAllByStatus(
                status,
                pageable
        );

        return PageResponse.from(
                leaveRequests.map(mapper::toDto)
        );
    }

    @Transactional(readOnly = true)
    public PageResponse<LeaveRequestResponse> findAllByType(
            LeaveType type,
            int page,
            int size
    ) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("type").ascending()
        );

        Page<LeaveRequest> leaveRequests = repository.findAllByType(
                type,
                pageable
        );

        return PageResponse.from(
                leaveRequests.map(mapper::toDto)
        );
    }

    @Transactional(readOnly = true)
    public PageResponse<LeaveRequestResponse> findAllByStatusAndType(
            LeaveStatus status,
            LeaveType type,
            int page,
            int size
    ) {

        Pageable pageable = PageRequest.of(
                page,
                size
        );

        Page<LeaveRequest> leaveRequests = repository.findAllByStatusAndType(
                status,
                type,
                pageable
        );

        return PageResponse.from(
                leaveRequests.map(mapper::toDto)
        );
    }

    // endregion

    // region جست‌وجو بر اساس بازه زمانی

    @Transactional(readOnly = true)
    public PageResponse<LeaveRequestResponse> findAllByStartDateBetween(
            LocalDate startDate,
            LocalDate endDate,
            int page,
            int size
    ) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("start_date").descending()
        );

        Page<LeaveRequest> leaveRequests = repository.findAllByStartDateBetween(
                startDate,
                endDate,
                pageable
        );

        return PageResponse.from(
                leaveRequests.map(mapper::toDto)
        );
    }

    @Transactional(readOnly = true)
    public PageResponse<LeaveRequestResponse> findAllByEmployeeIdAndStartDateBetween(
            UUID employeeId,
            LocalDate startDate,
            LocalDate endDate,
            int page,
            int size
    ) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("employee_id").ascending()
        );

        Page<LeaveRequest> leaveRequests = repository.findAllByEmployeeIdAndStartDateBetween(
                employeeId,
                startDate,
                endDate,
                pageable
        );

        return PageResponse.from(
                leaveRequests.map(mapper::toDto)
        );
    }

    @Transactional(readOnly = true)
    public PageResponse<LeaveRequestResponse> findAllByEmployeeIdAndStatusAndStartDateBetween(
            UUID employeeId,
            LeaveStatus status,
            LocalDate startDate,
            LocalDate endDate,
            int page,
            int size
    ) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("employee_id").ascending()
        );

        Page<LeaveRequest> leaveRequests = repository.findAllByEmployeeIdAndStatusAndStartDateBetween(
                employeeId,
                status,
                startDate,
                endDate,
                pageable
        );

        return PageResponse.from(
                leaveRequests.map(mapper::toDto)
        );
    }

    // endregion

    // region جست‌وجو بر اساس هم‌پوشانی بازه مرخصی

    @Transactional(readOnly = true)
    public PageResponse<LeaveRequestResponse> findAllByStartDateLessThanEqualAndEndDateGreaterThanEqual(
            LocalDate endDate,
            LocalDate startDate,
            int page,
            int size
    ) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("end_date").descending()
        );

        Page<LeaveRequest> leaveRequests = repository.findAllByStartDateLessThanEqualAndEndDateGreaterThanEqual(
                endDate,
                startDate,
                pageable
        );

        return PageResponse.from(
                leaveRequests.map(mapper::toDto)
        );
    }

    @Transactional(readOnly = true)
    public PageResponse<LeaveRequestResponse> findAllByEmployeeIdAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
            UUID employeeId,
            LocalDate endDate,
            LocalDate startDate,
            int page,
            int size
    ) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("employee_id").ascending()
        );

        Page<LeaveRequest> leaveRequests = repository.findAllByEmployeeIdAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
                employeeId,
                endDate,
                startDate,
                pageable
        );

        return PageResponse.from(
                leaveRequests.map(mapper::toDto)
        );
    }

    @Transactional(readOnly = true)
    public PageResponse<LeaveRequestResponse> findAllByEmployeeIdAndStatusAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
            UUID employeeId,
            LeaveStatus status,
            LocalDate endDate,
            LocalDate startDate,
            int page,
            int size
    ) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("employee_id").ascending()
        );

        Page<LeaveRequest> leaveRequests = repository.findAllByEmployeeIdAndStatusAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
                employeeId,
                status,
                endDate,
                startDate,
                pageable
        );

        return PageResponse.from(
                leaveRequests.map(mapper::toDto)
        );
    }

    // endregion

    // region بررسی وجود درخواست مرخصی

    @Transactional(readOnly = true)
    public boolean existsByEmployeeIdAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
            UUID employeeId,
            LocalDate endDate,
            LocalDate startDate
    ) {

        return repository
                .existsByEmployeeIdAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
                        employeeId, endDate, startDate);
    }

    @Transactional(readOnly = true)
    public boolean existsByEmployeeIdAndStatusAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
            UUID employeeId,
            LeaveStatus status,
            LocalDate endDate,
            LocalDate startDate
    ) {

        return repository
                .existsByEmployeeIdAndStatusAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
                        employeeId, status, endDate, startDate);
    }

    // endregion

    // region جست‌وجو بر اساس تأییدکننده

    @Transactional(readOnly = true)
    public PageResponse<LeaveRequestResponse> findAllByApprovedByUserId(
            UUID userId,
            int page,
            int size
    ) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("user_id").ascending()
        );

        Page<LeaveRequest> leaveRequests = repository.findAllByApprovedByUserId(
                userId,
                pageable
        );

        return PageResponse.from(
                leaveRequests.map(mapper::toDto)
        );
    }

    @Transactional(readOnly = true)
    public PageResponse<LeaveRequestResponse> findAllByApprovedByUserIdAndStatus(
            UUID userId,
            LeaveStatus status,
            int page,
            int size
    ) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("user_id").ascending()
        );

        Page<LeaveRequest> leaveRequests = repository.findAllByApprovedByUserIdAndStatus(
                userId,
                status,
                pageable
        );

        return PageResponse.from(
                leaveRequests.map(mapper::toDto)
        );
    }

    // endregion

    // region مرتب‌سازی درخواست‌های مرخصی

    @Transactional(readOnly = true)
    public PageResponse<LeaveRequestResponse> findAllByEmployeeIdOrderByStartDateDesc(
            UUID employeeId,
            int page,
            int size
    ) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("start_date").descending()
        );

        Page<LeaveRequest> leaveRequests = repository.findAllByEmployeeIdOrderByStartDateDesc(
                employeeId,
                pageable
        );

        return PageResponse.from(
                leaveRequests.map(mapper::toDto)
        );
    }

    @Transactional(readOnly = true)
    public PageResponse<LeaveRequestResponse> findAllByOrderByStartDateDesc(
            int page,
            int size
    ) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("start_date").descending()
        );

        Page<LeaveRequest> leaveRequests = repository.findAllByOrderByStartDateDesc(
                pageable
        );

        return PageResponse.from(
                leaveRequests.map(mapper::toDto)
        );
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