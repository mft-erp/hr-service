package com.mftplus.hr.attendances.service;

import com.mftplus.hr.attendances.dto.request.ShiftAssignmentPatchRequest;
import com.mftplus.hr.attendances.dto.request.ShiftAssignmentRequest;
import com.mftplus.hr.attendances.dto.response.ShiftAssignmentResponse;
import com.mftplus.hr.attendances.exception.AttendanceRecordNotFoundException;
import com.mftplus.hr.attendances.exception.ShiftAssignmentNotFoundException;
import com.mftplus.hr.attendances.exception.ShiftNotFoundException;
import com.mftplus.hr.attendances.mapper.ShiftAssignmentMapper;
import com.mftplus.hr.attendances.model.AttendanceRecord;
import com.mftplus.hr.attendances.model.Shift;
import com.mftplus.hr.attendances.model.ShiftAssignment;
import com.mftplus.hr.attendances.repository.ShiftAssignmentRepository;
import com.mftplus.hr.attendances.repository.ShiftRepository;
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
 * سرویس مدیریت تخصیص شیفت‌های کاری.
 *
 * <p>عملیات ثبت، ویرایش، حذف و بازیابی تخصیص شیفت‌های کاری را فراهم می‌کند.
 * مدیریت ارتباط با شیفت کاری و اعتبارسنجی‌های مرتبط با تخصیص شیفت
 * در این سرویس انجام می‌شود.</p>
 *
 * @author siyavash-afeilyzadeh
 * @see ShiftAssignmentRepository
 * @see ShiftAssignmentMapper
 * @see ShiftRepository
 * @see ShiftAssignment
 * @see Shift
 * @since 1.0.0
 */
@Service
@Transactional
public class ShiftAssignmentService {

    // region زیرساخت

    private final ShiftAssignmentRepository repository;
    private final ShiftAssignmentMapper mapper;
    private final ShiftRepository shiftRepository;

    public ShiftAssignmentService(
            ShiftAssignmentRepository repository,
            ShiftAssignmentMapper mapper,
            ShiftRepository shiftRepository
    ) {
        this.repository = repository;
        this.mapper = mapper;
        this.shiftRepository = shiftRepository;
    }

    // endregion

    // region عملیات CRUD
    public ShiftAssignmentResponse create(ShiftAssignmentRequest request) {

        Shift shift = getShift(request.shiftId());

        ShiftAssignment shiftAssignment = mapper.toEntity(request);
        shiftAssignment.setShift(shift);

        ShiftAssignment savedShiftAssignment = repository.saveAndFlush(shiftAssignment);

        return mapper.toDto(savedShiftAssignment);
    }

    public List<ShiftAssignmentResponse> saveAll(
            Iterable<ShiftAssignment> shiftAssignments
    ) {
        return mapper.toResponseList(
                repository.saveAll(shiftAssignments)
        );
    }

    public ShiftAssignmentResponse update(
            UUID id,
            ShiftAssignmentRequest request
    ) {

        ShiftAssignment shiftAssignment = getShiftAssignment(id);

        Shift shift = getShift(
                request.shiftId()
        );

        shiftAssignment.setWorkDate(request.workDate());
        shiftAssignment.setShift(shift);
        shiftAssignment.setEmployeeId(request.employeeId());

        return mapper.toDto(
                repository.saveAndFlush(shiftAssignment)
        );
    }

    public List<ShiftAssignmentResponse> updateAll(
            Iterable<ShiftAssignment> shiftAssignments
    ) {
        return mapper.toResponseList(
                repository.saveAll(shiftAssignments)
        );
    }

    public ShiftAssignmentResponse patch(
            UUID id,
            ShiftAssignmentPatchRequest request
    ) {

        ShiftAssignment shiftAssignment = getShiftAssignment(id);

        if (request.shiftId() != null) {
            getShift(request.shiftId());
        }

        mapper.updateEntity(request, shiftAssignment);

        if (request.shiftId() != null) {
            shiftAssignment.setShift(getShift(request.shiftId()));
        }

        return mapper.toDto(
                repository.saveAndFlush(shiftAssignment)
        );
    }

    public void delete(UUID id) {

        ShiftAssignment shiftAssignment = getShiftAssignment(id);

        shiftAssignment.setDeleted(true);
        shiftAssignment.setDeletedAt(Instant.now());
    }

    @Transactional(readOnly = true)
    public ShiftAssignmentResponse findById(UUID id) {
        return mapper.toDto(getShiftAssignment(id));
    }

    @Transactional(readOnly = true)
    public PageResponse<ShiftAssignmentResponse> findAll(int page, int size) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("id").ascending()
        );

        Page<ShiftAssignment> shiftAssignments = repository.findAll(pageable);

        return PageResponse.from(
                shiftAssignments.map(mapper::toDto)
        );
    }

    // endregion

    // region جست‌وجو بر اساس کارمند

    @Transactional(readOnly = true)
    public PageResponse<ShiftAssignmentResponse> findAllByEmployeeId(
            UUID employeeId,
            int page,
            int size
    ) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("workDate").ascending()
        );

        Page<ShiftAssignment> shiftAssignments = repository.findAllByEmployeeId(
                employeeId,
                pageable
        );

        return PageResponse.from(
                shiftAssignments.map(mapper::toDto)
        );
    }

    @Transactional(readOnly = true)
    public PageResponse<ShiftAssignmentResponse> findAllByEmployeeIdAndWorkDateBetween(
            UUID employeeId,
            LocalDate startDate,
            LocalDate endDate,
            int page,
            int size
    ) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("workDate").ascending()
        );

        Page<ShiftAssignment> shiftAssignments =
                repository.findAllByEmployeeIdAndWorkDateBetween(
                        employeeId,
                        startDate,
                        endDate,
                        pageable
                );

        return PageResponse.from(
                shiftAssignments.map(mapper::toDto)
        );
    }

    @Transactional(readOnly = true)
    public PageResponse<ShiftAssignmentResponse> findAllByEmployeeIdAndWorkDate(
            UUID employeeId,
            LocalDate workDate,
            int page,
            int size
    ) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("workDate").ascending()
        );

        Page<ShiftAssignment> shiftAssignments =
                repository.findAllByEmployeeIdAndWorkDate(
                        employeeId,
                        workDate,
                        pageable
                );

        return PageResponse.from(
                shiftAssignments.map(mapper::toDto)
        );
    }

    // endregion

    // region جست‌وجو بر اساس تاریخ

    @Transactional(readOnly = true)
    public PageResponse<ShiftAssignmentResponse> findAllByWorkDate(
            LocalDate workDate,
            int page,
            int size
    ) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("workDate").ascending()
        );

        Page<ShiftAssignment> shiftAssignments = repository.findAllByWorkDate(
                workDate,
                pageable
        );

        return PageResponse.from(
                shiftAssignments.map(mapper::toDto)
        );
    }

    @Transactional(readOnly = true)
    public PageResponse<ShiftAssignmentResponse> findAllByWorkDateBetween(
            LocalDate startDate,
            LocalDate endDate,
            int page,
            int size
    ) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("workDate").ascending()
        );

        Page<ShiftAssignment> shiftAssignments = repository.findAllByWorkDateBetween(
                startDate,
                endDate,
                pageable
        );

        return PageResponse.from(
                shiftAssignments.map(mapper::toDto)
        );
    }

    // endregion

    // region جست‌وجو بر اساس شیفت

    @Transactional(readOnly = true)
    public PageResponse<ShiftAssignmentResponse> findAllByShiftId(
            UUID shiftId,
            int page,
            int size
    ) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("workDate").ascending()
        );

        Page<ShiftAssignment> shiftAssignments = repository.findAllByShiftId(
                shiftId,
                pageable
        );

        return PageResponse.from(
                shiftAssignments.map(mapper::toDto)
        );
    }

    @Transactional(readOnly = true)
    public PageResponse<ShiftAssignmentResponse> findAllByShiftIdAndWorkDate(
            UUID shiftId,
            LocalDate workDate,
            int page,
            int size
    ) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("workDate").ascending()
        );

        Page<ShiftAssignment> shiftAssignments =
                repository.findAllByShiftIdAndWorkDate(
                        shiftId,
                        workDate,
                        pageable
                );

        return PageResponse.from(
                shiftAssignments.map(mapper::toDto)
        );
    }

    // endregion

    // region بررسی وجود تخصیص

    @Transactional(readOnly = true)
    public boolean existsByEmployeeIdAndWorkDate(
            UUID employeeId,
            LocalDate workDate
    ) {
        return repository.existsByEmployeeIdAndWorkDate(employeeId, workDate);
    }

    @Transactional(readOnly = true)
    public boolean existsByEmployeeIdAndWorkDateAndShiftId(
            UUID employeeId,
            LocalDate workDate,
            UUID shiftId
    ) {
        return repository.existsByEmployeeIdAndWorkDateAndShiftId(
                employeeId,
                workDate,
                shiftId
        );
    }

    // endregion

    // region جست‌وجو بر اساس حضور و غیاب

    @Transactional(readOnly = true)
    public PageResponse<ShiftAssignmentResponse> findAllByAttendanceRecordIsNotNull(
            int page,
            int size
    ) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("workDate").ascending()
        );

        Page<ShiftAssignment> shiftAssignments =
                repository.findAllByAttendanceRecordIsNotNull(pageable);

        return PageResponse.from(
                shiftAssignments.map(mapper::toDto)
        );
    }

    @Transactional(readOnly = true)
    public PageResponse<ShiftAssignmentResponse> findAllByAttendanceRecordIsNull(
            int page,
            int size
    ) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("workDate").ascending()
        );

        Page<ShiftAssignment> shiftAssignments =
                repository.findAllByAttendanceRecordIsNull(pageable);

        return PageResponse.from(
                shiftAssignments.map(mapper::toDto)
        );
    }

    // endregion

    // region PRIVATE HELPER METHODS

    private ShiftAssignment getShiftAssignment(UUID id) {

        ShiftAssignment shiftAssignment = repository.findById(id)
                .orElseThrow(() ->
                        new ShiftAssignmentNotFoundException(id)
                );

        if (shiftAssignment.isDeleted()) {
            throw new ShiftAssignmentNotFoundException(id);
        }

        return shiftAssignment;
    }

    private Shift getShift(UUID id) {

        Shift shift = shiftRepository.findById(id)
                .orElseThrow(() ->
                        new ShiftNotFoundException(id)
                );

        if (shift.isDeleted()) {
            throw new ShiftNotFoundException(id);
        }

        return shift;
    }

    // endregion
}
