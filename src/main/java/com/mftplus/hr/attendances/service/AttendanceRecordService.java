package com.mftplus.hr.attendances.service;

import com.mftplus.hr.attendances.dto.request.AttendanceRecordPatchRequest;
import com.mftplus.hr.attendances.dto.request.AttendanceRecordRequest;
import com.mftplus.hr.attendances.dto.response.AttendanceRecordResponse;
import com.mftplus.hr.attendances.enums.AttendanceStatus;
import com.mftplus.hr.attendances.exception.AttendanceRecordNotFoundException;
import com.mftplus.hr.attendances.exception.ShiftAssignmentNotFoundException;
import com.mftplus.hr.attendances.mapper.AttendanceRecordMapper;
import com.mftplus.hr.attendances.model.AttendanceRecord;
import com.mftplus.hr.attendances.model.ShiftAssignment;
import com.mftplus.hr.attendances.repository.AttendanceRecordRepository;
import com.mftplus.hr.attendances.repository.ShiftAssignmentRepository;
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
 * سرویس مدیریت سوابق حضور و غیاب.
 *
 * <p>عملیات ثبت، ویرایش، حذف و بازیابی سوابق حضور و غیاب را فراهم می‌کند.
 * مدیریت روابط و اعتبارسنجی‌های مرتبط با تخصیص شیفت در این سرویس انجام می‌شود.</p>
 *
 * @author siyavash-afeilyzadeh
 * @see AttendanceRecordRepository
 * @see AttendanceRecordMapper
 * @see AttendanceRecord
 * @since 1.0.0
 */
@Service
@Transactional
public class AttendanceRecordService {

    // region زیرساخت

    private final AttendanceRecordRepository repository;
    private final ShiftAssignmentRepository shiftAssignmentRepository;
    private final AttendanceRecordMapper mapper;

    public AttendanceRecordService(
            AttendanceRecordRepository repository,
            ShiftAssignmentRepository shiftAssignmentRepository,
            AttendanceRecordMapper mapper
    ) {
        this.repository = repository;
        this.shiftAssignmentRepository = shiftAssignmentRepository;
        this.mapper = mapper;
    }

    // endregion

    // region عملیات CRUD

    public AttendanceRecordResponse create(AttendanceRecordRequest request) {

        ShiftAssignment shiftAssignment = getShiftAssignment(
                request.shiftAssignmentId()
        );

        validateEmployeeAssignment(
                request.employeeId(),
                shiftAssignment
        );

        AttendanceRecord attendanceRecord = mapper.toEntity(request);
        attendanceRecord.setShiftAssignment(shiftAssignment);

        return mapper.toDto(
                repository.saveAndFlush(attendanceRecord)
        );
    }

    public List<AttendanceRecordResponse> saveAll(
            Iterable<AttendanceRecord> attendanceRecords
    ) {
        return mapper.toResponseList(
                repository.saveAll(attendanceRecords)
        );
    }

    public AttendanceRecordResponse update(
            UUID id,
            AttendanceRecordRequest request
    ) {

        AttendanceRecord attendanceRecord = getAttendanceRecord(id);

        ShiftAssignment shiftAssignment = getShiftAssignment(
                request.shiftAssignmentId()
        );

        validateEmployeeAssignment(
                request.employeeId(),
                shiftAssignment
        );

        attendanceRecord.setWorkDate(request.workDate());
        attendanceRecord.setCheckIn(request.checkIn());
        attendanceRecord.setCheckOut(request.checkOut());
        attendanceRecord.setWorkedMinutes(request.workedMinutes());
        attendanceRecord.setLateMinutes(request.lateMinutes());
        attendanceRecord.setOvertimeMinutes(request.overtimeMinutes());
        attendanceRecord.setStatus(request.status());
        attendanceRecord.setEmployeeId(request.employeeId());
        attendanceRecord.setShiftAssignment(shiftAssignment);

        return mapper.toDto(
                repository.saveAndFlush(attendanceRecord)
        );
    }

    public List<AttendanceRecordResponse> updateAll(
            Iterable<AttendanceRecord> attendanceRecords
    ) {
        return mapper.toResponseList(
                repository.saveAll(attendanceRecords)
        );
    }

    public AttendanceRecordResponse patch(
            UUID id,
            AttendanceRecordPatchRequest request
    ) {

        AttendanceRecord attendanceRecord = getAttendanceRecord(id);

        UUID employeeId = request.employeeId() != null
                ? request.employeeId()
                : attendanceRecord.getEmployeeId();

        ShiftAssignment shiftAssignment = request.shiftAssignmentId() != null
                ? getShiftAssignment(request.shiftAssignmentId())
                : attendanceRecord.getShiftAssignment();

        validateEmployeeAssignment(employeeId, shiftAssignment);

        mapper.updateEntity(request, attendanceRecord);

        attendanceRecord.setEmployeeId(employeeId);
        attendanceRecord.setShiftAssignment(shiftAssignment);

        return mapper.toDto(
                repository.saveAndFlush(attendanceRecord)
        );
    }

    public void delete(UUID id) {

        AttendanceRecord attendanceRecord = getAttendanceRecord(id);

        attendanceRecord.setDeleted(true);
        attendanceRecord.setDeletedAt(Instant.now());
    }

    public void deleteAllById(Iterable<UUID> ids) {

        for (UUID id : ids) {

            AttendanceRecord attendanceRecord = getAttendanceRecord(id);

            attendanceRecord.setDeleted(true);
            attendanceRecord.setDeletedAt(Instant.now());
        }
    }

    @Transactional(readOnly = true)
    public AttendanceRecordResponse findById(UUID id) {
        return mapper.toDto(getAttendanceRecord(id));
    }

    @Transactional(readOnly = true)
    public PageResponse<AttendanceRecordResponse> findAll(int page, int size) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("id").ascending()
        );

        Page<AttendanceRecord> records = repository.findAll(pageable);

        return PageResponse.from(
                records.map(mapper::toDto)
        );
    }

    // endregion

    // region جست‌وجو بر اساس تاریخ

    @Transactional(readOnly = true)
    public PageResponse<AttendanceRecordResponse> findAllByWorkDate(
            LocalDate date,
            int page,
            int size
    ) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("workDate").ascending()
        );

        Page<AttendanceRecord> records = repository.findAllByWorkDate(
                date,
                pageable
        );

        return PageResponse.from(
                records.map(mapper::toDto)
        );
    }

    @Transactional(readOnly = true)
    public PageResponse<AttendanceRecordResponse> findAllByWorkDateBetween(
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

        Page<AttendanceRecord> records = repository.findAllByWorkDateBetween(
                startDate,
                endDate,
                pageable
        );

        return PageResponse.from(
                records.map(mapper::toDto)
        );
    }

    // endregion

    // region جست‌وجو بر اساس زمان ورود و خروج

    @Transactional(readOnly = true)
    public PageResponse<AttendanceRecordResponse> findAllByWorkDateAndCheckInBefore(
            LocalDate date,
            Instant time,
            int page,
            int size
    ) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("workDate").ascending()
        );

        Page<AttendanceRecord> records = repository.findAllByWorkDateAndCheckInBefore(
                date,
                time,
                pageable
        );

        return PageResponse.from(
                records.map(mapper::toDto)
        );
    }

    @Transactional(readOnly = true)
    public PageResponse<AttendanceRecordResponse> findAllByWorkDateAndCheckInAfter(
            LocalDate date,
            Instant time,
            int page,
            int size
    ) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("workDate").ascending()
        );

        Page<AttendanceRecord> records = repository.findAllByWorkDateAndCheckInAfter(
                date,
                time,
                pageable
        );

        return PageResponse.from(
                records.map(mapper::toDto)
        );
    }

    @Transactional(readOnly = true)
    public PageResponse<AttendanceRecordResponse> findAllByWorkDateBetweenAndCheckInBefore(
            LocalDate startDate,
            LocalDate endDate,
            Instant time,
            int page,
            int size
    ) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("workDate").ascending()
        );

        Page<AttendanceRecord> records = repository.findAllByWorkDateBetweenAndCheckInBefore(
                startDate,
                endDate,
                time,
                pageable
        );

        return PageResponse.from(
                records.map(mapper::toDto)
        );
    }

    @Transactional(readOnly = true)
    public PageResponse<AttendanceRecordResponse> findAllByWorkDateBetweenAndCheckInAfter(
            LocalDate startDate,
            LocalDate endDate,
            Instant time,
            int page,
            int size
    ) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("workDate").ascending()
        );

        Page<AttendanceRecord> records = repository.findAllByWorkDateBetweenAndCheckInAfter(
                startDate,
                endDate,
                time,
                pageable
        );

        return PageResponse.from(
                records.map(mapper::toDto)
        );
    }

    @Transactional(readOnly = true)
    public PageResponse<AttendanceRecordResponse> findAllByWorkDateAndCheckOutBefore(
            LocalDate date,
            Instant time,
            int page,
            int size
    ) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("workDate").ascending()
        );

        Page<AttendanceRecord> records = repository.findAllByWorkDateAndCheckOutBefore(
                date,
                time,
                pageable
        );

        return PageResponse.from(
                records.map(mapper::toDto)
        );
    }

    @Transactional(readOnly = true)
    public PageResponse<AttendanceRecordResponse> findAllByWorkDateAndCheckOutAfter(
            LocalDate date,
            Instant time,
            int page,
            int size
    ) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("workDate").ascending()
        );

        Page<AttendanceRecord> records = repository.findAllByWorkDateAndCheckOutAfter(
                date,
                time,
                pageable
        );

        return PageResponse.from(
                records.map(mapper::toDto)
        );
    }

    @Transactional(readOnly = true)
    public PageResponse<AttendanceRecordResponse> findAllByWorkDateBetweenAndCheckOutBefore(
            LocalDate startDate,
            LocalDate endDate,
            Instant time,
            int page,
            int size
    ) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("workDate").ascending()
        );

        Page<AttendanceRecord> records = repository.findAllByWorkDateBetweenAndCheckOutBefore(
                startDate,
                endDate,
                time,
                pageable
        );

        return PageResponse.from(
                records.map(mapper::toDto)
        );
    }

    @Transactional(readOnly = true)
    public PageResponse<AttendanceRecordResponse> findAllByWorkDateBetweenAndCheckOutAfter(
            LocalDate startDate,
            LocalDate endDate,
            Instant time,
            int page,
            int size
    ) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("workDate").ascending()
        );

        Page<AttendanceRecord> records = repository.findAllByWorkDateBetweenAndCheckOutAfter(
                startDate,
                endDate,
                time,
                pageable
        );

        return PageResponse.from(
                records.map(mapper::toDto)
        );
    }

    // endregion

    // region جست‌وجو بر اساس کارمند

    @Transactional(readOnly = true)
    public PageResponse<AttendanceRecordResponse> findAllByEmployeeIdAndWorkDate(
            UUID employeeId,
            LocalDate date,
            int page,
            int size
    ) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("workDate").ascending()
        );

        Page<AttendanceRecord> records = repository.findAllByEmployeeIdAndWorkDate(
                employeeId,
                date,
                pageable
        );

        return PageResponse.from(
                records.map(mapper::toDto)
        );
    }

    @Transactional(readOnly = true)
    public PageResponse<AttendanceRecordResponse> findAllByEmployeeIdAndWorkDateBetween(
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

        Page<AttendanceRecord> records = repository.findAllByEmployeeIdAndWorkDateBetween(
                employeeId,
                startDate,
                endDate,
                pageable
        );

        return PageResponse.from(
                records.map(mapper::toDto)
        );
    }

    @Transactional(readOnly = true)
    public PageResponse<AttendanceRecordResponse> findAllByEmployeeIdOrderByWorkDateDesc(
            UUID employeeId,
            int page,
            int size
    ) {

        Pageable pageable = PageRequest.of(page, size);

        Page<AttendanceRecord> records = repository.findAllByEmployeeIdOrderByWorkDateDesc(
                employeeId,
                pageable
        );

        return PageResponse.from(
                records.map(mapper::toDto)
        );
    }

    @Transactional(readOnly = true)
    public boolean existsByEmployeeIdAndWorkDate(
            UUID employeeId,
            LocalDate date
    ) {
        return repository.existsByEmployeeIdAndWorkDate(employeeId, date);
    }

    // endregion

    // region جست‌وجوی زمان ورود و خروج یک کارمند

    @Transactional(readOnly = true)
    public PageResponse<AttendanceRecordResponse> findAllByEmployeeIdAndWorkDateAndCheckInBefore(
            UUID employeeId,
            LocalDate date,
            Instant time,
            int page,
            int size
    ) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("workDate").ascending()
        );

        Page<AttendanceRecord> records = repository.findAllByEmployeeIdAndWorkDateAndCheckInBefore(
                employeeId,
                date,
                time,
                pageable
        );

        return PageResponse.from(
                records.map(mapper::toDto)
        );
    }

    @Transactional(readOnly = true)
    public PageResponse<AttendanceRecordResponse> findAllByEmployeeIdAndWorkDateAndCheckInAfter(
            UUID employeeId,
            LocalDate date,
            Instant time,
            int page,
            int size
    ) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("workDate").ascending()
        );

        Page<AttendanceRecord> records = repository.findAllByEmployeeIdAndWorkDateAndCheckInAfter(
                employeeId,
                date,
                time,
                pageable
        );

        return PageResponse.from(
                records.map(mapper::toDto)
        );
    }

    @Transactional(readOnly = true)
    public PageResponse<AttendanceRecordResponse> findAllByEmployeeIdAndWorkDateBetweenAndCheckInBefore(
            UUID employeeId,
            LocalDate startDate,
            LocalDate endDate,
            Instant time,
            int page,
            int size
    ) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("workDate").ascending()
        );

        Page<AttendanceRecord> records = repository.findAllByEmployeeIdAndWorkDateBetweenAndCheckInBefore(
                employeeId,
                startDate,
                endDate,
                time,
                pageable
        );

        return PageResponse.from(
                records.map(mapper::toDto)
        );
    }

    @Transactional(readOnly = true)
    public PageResponse<AttendanceRecordResponse> findAllByEmployeeIdAndWorkDateBetweenAndCheckInAfter(
            UUID employeeId,
            LocalDate startDate,
            LocalDate endDate,
            Instant time,
            int page,
            int size
    ) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("workDate").ascending()
        );

        Page<AttendanceRecord> records = repository.findAllByEmployeeIdAndWorkDateBetweenAndCheckInAfter(
                employeeId,
                startDate,
                endDate,
                time,
                pageable
        );

        return PageResponse.from(
                records.map(mapper::toDto)
        );
    }

    @Transactional(readOnly = true)
    public PageResponse<AttendanceRecordResponse> findAllByEmployeeIdAndWorkDateAndCheckOutBefore(
            UUID employeeId,
            LocalDate date,
            Instant time,
            int page,
            int size
    ) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("workDate").ascending()
        );

        Page<AttendanceRecord> records = repository.findAllByEmployeeIdAndWorkDateAndCheckOutBefore(
                employeeId,
                date,
                time,
                pageable
        );

        return PageResponse.from(
                records.map(mapper::toDto)
        );
    }

    @Transactional(readOnly = true)
    public PageResponse<AttendanceRecordResponse> findAllByEmployeeIdAndWorkDateAndCheckOutAfter(
            UUID employeeId,
            LocalDate date,
            Instant time,
            int page,
            int size
    ) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("workDate").ascending()
        );

        Page<AttendanceRecord> records = repository.findAllByEmployeeIdAndWorkDateAndCheckOutAfter(
                employeeId,
                date,
                time,
                pageable
        );

        return PageResponse.from(
                records.map(mapper::toDto)
        );
    }

    @Transactional(readOnly = true)
    public PageResponse<AttendanceRecordResponse> findAllByEmployeeIdAndWorkDateBetweenAndCheckOutBefore(
            UUID employeeId,
            LocalDate startDate,
            LocalDate endDate,
            Instant time,
            int page,
            int size
    ) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("workDate").ascending()
        );

        Page<AttendanceRecord> records = repository.findAllByEmployeeIdAndWorkDateBetweenAndCheckOutBefore(
                employeeId,
                startDate,
                endDate,
                time,
                pageable
        );

        return PageResponse.from(
                records.map(mapper::toDto)
        );
    }

    @Transactional(readOnly = true)
    public PageResponse<AttendanceRecordResponse> findAllByEmployeeIdAndWorkDateBetweenAndCheckOutAfter(
            UUID employeeId,
            LocalDate startDate,
            LocalDate endDate,
            Instant time,
            int page,
            int size
    ) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("workDate").ascending()
        );

        Page<AttendanceRecord> records = repository.findAllByEmployeeIdAndWorkDateBetweenAndCheckOutAfter(
                employeeId,
                startDate,
                endDate,
                time,
                pageable
        );

        return PageResponse.from(
                records.map(mapper::toDto)
        );
    }

    // endregion

    // region جست‌وجو بر اساس وضعیت حضور و غیاب

    @Transactional(readOnly = true)
    public PageResponse<AttendanceRecordResponse> findAllByStatus(
            AttendanceStatus status,
            int page,
            int size
    ) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("workDate").ascending()
        );

        Page<AttendanceRecord> records = repository.findAllByStatus(
                status,
                pageable
        );

        return PageResponse.from(
                records.map(mapper::toDto)
        );
    }

    @Transactional(readOnly = true)
    public PageResponse<AttendanceRecordResponse> findAllByEmployeeIdAndStatus(
            UUID employeeId,
            AttendanceStatus status,
            int page,
            int size
    ) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("workDate").ascending()
        );

        Page<AttendanceRecord> records = repository.findAllByEmployeeIdAndStatus(
                employeeId,
                status,
                pageable
        );

        return PageResponse.from(
                records.map(mapper::toDto)
        );
    }

    @Transactional(readOnly = true)
    public PageResponse<AttendanceRecordResponse> findAllByStatusAndWorkDate(
            AttendanceStatus status,
            LocalDate date,
            int page,
            int size
    ) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("workDate").ascending()
        );

        Page<AttendanceRecord> records = repository.findAllByStatusAndWorkDate(
                status,
                date,
                pageable
        );

        return PageResponse.from(
                records.map(mapper::toDto)
        );
    }

    @Transactional(readOnly = true)
    public PageResponse<AttendanceRecordResponse> findAllByStatusAndWorkDateBetween(
            AttendanceStatus status,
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

        Page<AttendanceRecord> records = repository.findAllByStatusAndWorkDateBetween(
                status,
                startDate,
                endDate,
                pageable
        );

        return PageResponse.from(
                records.map(mapper::toDto)
        );
    }

    // endregion

    // region جست‌وجو بر اساس تخصیص شیفت

    @Transactional(readOnly = true)
    public PageResponse<AttendanceRecordResponse> findAllByShiftAssignmentIsNull(
            int page,
            int size
    ) {

        Pageable pageable = PageRequest.of(page, size);

        Page<AttendanceRecord> records = repository.findAllByShiftAssignmentIsNull(
                pageable
        );

        return PageResponse.from(
                records.map(mapper::toDto)
        );
    }

    @Transactional(readOnly = true)
    public PageResponse<AttendanceRecordResponse> findAllByShiftAssignmentId(
            UUID shiftAssignmentId,
            int page,
            int size
    ) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("workDate").ascending()
        );

        Page<AttendanceRecord> records = repository.findAllByShiftAssignmentId(
                shiftAssignmentId,
                pageable
        );

        return PageResponse.from(
                records.map(mapper::toDto)
        );
    }

    @Transactional(readOnly = true)
    public PageResponse<AttendanceRecordResponse> findAllByEmployeeIdAndShiftAssignmentId(
            UUID employeeId,
            UUID shiftAssignmentId,
            int page,
            int size
    ) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("workDate").ascending()
        );

        Page<AttendanceRecord> records = repository.findAllByEmployeeIdAndShiftAssignmentId(
                employeeId,
                shiftAssignmentId,
                pageable
        );

        return PageResponse.from(
                records.map(mapper::toDto)
        );
    }

    @Transactional(readOnly = true)
    public PageResponse<AttendanceRecordResponse> findAllByEmployeeIdAndShiftAssignmentIsNull(
            UUID employeeId,
            int page,
            int size
    ) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("workDate").ascending()
        );

        Page<AttendanceRecord> records = repository.findAllByEmployeeIdAndShiftAssignmentIsNull(
                employeeId,
                pageable
        );

        return PageResponse.from(
                records.map(mapper::toDto)
        );
    }

    // endregion

    // region جست‌وجو بر اساس تأخیر و اضافه‌کاری

    @Transactional(readOnly = true)
    public PageResponse<AttendanceRecordResponse> findAllByLateMinutesGreaterThan(
            Integer minutes,
            int page,
            int size
    ) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("workDate").ascending()
        );

        Page<AttendanceRecord> records = repository.findAllByLateMinutesGreaterThan(
                minutes,
                pageable
        );

        return PageResponse.from(
                records.map(mapper::toDto)
        );
    }

    @Transactional(readOnly = true)
    public PageResponse<AttendanceRecordResponse> findAllByWorkDateBetweenAndLateMinutesGreaterThan(
            LocalDate startDate,
            LocalDate endDate,
            Integer minutes,
            int page,
            int size
    ) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("workDate").ascending()
        );

        Page<AttendanceRecord> records = repository.findAllByWorkDateBetweenAndLateMinutesGreaterThan(
                startDate,
                endDate,
                minutes,
                pageable
        );

        return PageResponse.from(
                records.map(mapper::toDto)
        );
    }

    @Transactional(readOnly = true)
    public PageResponse<AttendanceRecordResponse> findAllByEmployeeIdAndLateMinutesGreaterThan(
            UUID employeeId,
            Integer minutes,
            int page,
            int size
    ) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("workDate").ascending()
        );

        Page<AttendanceRecord> records = repository.findAllByEmployeeIdAndLateMinutesGreaterThan(
                employeeId,
                minutes,
                pageable
        );

        return PageResponse.from(
                records.map(mapper::toDto)
        );
    }

    @Transactional(readOnly = true)
    public PageResponse<AttendanceRecordResponse> findAllByOvertimeMinutesGreaterThan(
            Integer minutes,
            int page,
            int size
    ) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("workDate").ascending()
        );

        Page<AttendanceRecord> records = repository.findAllByOvertimeMinutesGreaterThan(
                minutes,
                pageable
        );

        return PageResponse.from(
                records.map(mapper::toDto)
        );
    }

    @Transactional(readOnly = true)
    public PageResponse<AttendanceRecordResponse> findAllByWorkDateBetweenAndOvertimeMinutesGreaterThan(
            LocalDate startDate,
            LocalDate endDate,
            Integer minutes,
            int page,
            int size
    ) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("workDate").ascending()
        );

        Page<AttendanceRecord> records = repository.findAllByWorkDateBetweenAndOvertimeMinutesGreaterThan(
                startDate,
                endDate,
                minutes,
                pageable
        );

        return PageResponse.from(
                records.map(mapper::toDto)
        );
    }

    @Transactional(readOnly = true)
    public PageResponse<AttendanceRecordResponse> findAllByEmployeeIdAndOvertimeMinutesGreaterThan(
            UUID employeeId,
            Integer minutes,
            int page,
            int size
    ) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("workDate").ascending()
        );

        Page<AttendanceRecord> records = repository.findAllByEmployeeIdAndOvertimeMinutesGreaterThan(
                employeeId,
                minutes,
                pageable
        );

        return PageResponse.from(
                records.map(mapper::toDto)
        );
    }

    // endregion

    // region شناسایی سوابق تردد ناقص

    @Transactional(readOnly = true)
    public PageResponse<AttendanceRecordResponse> findAllByCheckInIsNull(
            int page,
            int size
    ) {

        Pageable pageable = PageRequest.of(page, size);

        Page<AttendanceRecord> records = repository.findAllByCheckInIsNull(
                pageable
        );

        return PageResponse.from(
                records.map(mapper::toDto)
        );
    }

    @Transactional(readOnly = true)
    public PageResponse<AttendanceRecordResponse> findAllByWorkDateBetweenAndCheckInIsNull(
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

        Page<AttendanceRecord> records = repository.findAllByWorkDateBetweenAndCheckInIsNull(
                startDate,
                endDate,
                pageable
        );

        return PageResponse.from(
                records.map(mapper::toDto)
        );
    }

    @Transactional(readOnly = true)
    public PageResponse<AttendanceRecordResponse> findAllByCheckOutIsNull(
            int page,
            int size
    ) {

        Pageable pageable = PageRequest.of(page, size);

        Page<AttendanceRecord> records = repository.findAllByCheckOutIsNull(
                pageable
        );

        return PageResponse.from(
                records.map(mapper::toDto)
        );
    }

    @Transactional(readOnly = true)
    public PageResponse<AttendanceRecordResponse> findAllByWorkDateBetweenAndCheckOutIsNull(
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

        Page<AttendanceRecord> records = repository.findAllByWorkDateBetweenAndCheckOutIsNull(
                startDate,
                endDate,
                pageable
        );

        return PageResponse.from(
                records.map(mapper::toDto)
        );
    }

    // endregion

    // region PRIVATE HELPER METHODS

    private AttendanceRecord getAttendanceRecord(UUID id) {

        AttendanceRecord attendanceRecord = repository.findById(id)
                .orElseThrow(() ->
                        new AttendanceRecordNotFoundException(id)
                );

        if (attendanceRecord.isDeleted()) {
            throw new AttendanceRecordNotFoundException(id);
        }

        return attendanceRecord;
    }

    private ShiftAssignment getShiftAssignment(UUID id) {
        ShiftAssignment shiftAssignment = shiftAssignmentRepository.findById(id)
                .orElseThrow(() ->
                        new ShiftAssignmentNotFoundException(id)
                );

        if (shiftAssignment.isDeleted()) {
            throw new ShiftAssignmentNotFoundException(id);
        }

        return shiftAssignment;
    }

    private void validateEmployeeAssignment(
            UUID employeeId,
            ShiftAssignment shiftAssignment
    ) {
        if (!shiftAssignment.getEmployeeId().equals(employeeId)) {
            throw new IllegalArgumentException(
                    "Shift assignment does not belong to this employee"
            );
        }
    }

    // endregion

}