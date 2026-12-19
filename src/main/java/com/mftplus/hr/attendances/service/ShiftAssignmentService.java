package com.mftplus.hr.attendances.service;

import com.mftplus.hr.attendances.dto.ShiftAssignment.ShiftAssignmentPatchRequest;
import com.mftplus.hr.attendances.dto.ShiftAssignment.ShiftAssignmentRequest;
import com.mftplus.hr.attendances.dto.ShiftAssignment.ShiftAssignmentResponse;
import com.mftplus.hr.attendances.exception.AttendanceRecordNotFoundException;
import com.mftplus.hr.attendances.exception.ShiftAssignmentNotFoundException;
import com.mftplus.hr.attendances.exception.ShiftNotFoundException;
import com.mftplus.hr.attendances.model.AttendanceRecord;
import com.mftplus.hr.attendances.model.Shift;
import com.mftplus.hr.attendances.model.ShiftAssignment;
import com.mftplus.hr.attendances.repository.AttendanceRecordRepository;
import com.mftplus.hr.attendances.repository.ShiftAssignmentRepository;
import com.mftplus.hr.attendances.repository.ShiftRepository;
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
 * سرویس مدیریت تخصیص شیفت‌ها ({@link ShiftAssignment}).
 *
 * <p>این کلاس عملیات مدیریتی مربوط به تخصیص شیفت‌های کاری را انجام می‌دهد.
 * این کلاس بدون حالت (stateless) است و عملیات
 * دیتابیس را به {@link ShiftAssignmentRepository} می‌سپارد.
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
 * @see ShiftAssignmentRepository
 * @see ShiftAssignment
 */
@Service
@Transactional
public class ShiftAssignmentService {

    // region زیرساخت
    private final ShiftAssignmentRepository repository;
    private final ShiftRepository shiftRepository;
    private final AttendanceRecordRepository attendanceRecordRepository;

    public ShiftAssignmentService(
            ShiftAssignmentRepository repository,
            ShiftRepository shiftRepository,
            AttendanceRecordRepository attendanceRecordRepository) {
        this.repository = repository;
        this.shiftRepository = shiftRepository;
        this.attendanceRecordRepository = attendanceRecordRepository;
    }

    // endregion

    // region عملیات CRUD
    public ShiftAssignmentResponse create(ShiftAssignmentRequest request) {

        Shift shift = shiftRepository
                .findById(request.shiftId())
                .orElseThrow(
                        () -> new ShiftNotFoundException(request.shiftId())
                );

        AttendanceRecord attendanceRecord = attendanceRecordRepository
                .findById(request.attendanceRecordId())
                .orElseThrow(
                        () -> new AttendanceRecordNotFoundException(request.attendanceRecordId())
                );

        ShiftAssignment shiftAssignment = new ShiftAssignment(
                request.workDate(),
                shift,
                request.employeeId(),
                attendanceRecord
        );

        return ShiftAssignmentResponse.from(
                repository.saveAndFlush(shiftAssignment)
        );
    }

    public List<ShiftAssignment> saveAll(Iterable<ShiftAssignment> shiftAssignments) {
        return repository.saveAll(shiftAssignments);
    }

    public ShiftAssignmentResponse update(UUID id, ShiftAssignmentRequest request) {

        ShiftAssignment shiftAssignment = getShiftAssignment(id);

        Shift shift = shiftRepository
                .findById(request.shiftId())
                .orElseThrow(
                        () -> new ShiftNotFoundException(request.shiftId())
                );

        AttendanceRecord attendanceRecord = attendanceRecordRepository
                .findById(request.attendanceRecordId())
                .orElseThrow(
                        () -> new AttendanceRecordNotFoundException(request.attendanceRecordId())
                );

        shiftAssignment.setWorkDate(request.workDate());
        shiftAssignment.setShift(shift);
        shiftAssignment.setEmployeeId(request.employeeId());
        shiftAssignment.setAttendanceRecord(attendanceRecord);

        return ShiftAssignmentResponse.from(
                repository.saveAndFlush(shiftAssignment)
        );
    }

    public List<ShiftAssignment> updateAll(Iterable<ShiftAssignment> shiftAssignments) {
        return repository.saveAll(shiftAssignments);
    }

    public ShiftAssignmentResponse patch(UUID id, ShiftAssignmentPatchRequest request) {

        ShiftAssignment shiftAssignment = getShiftAssignment(id);

        if (request.workDate() != null) {
            shiftAssignment.setWorkDate(request.workDate());
        }

        if (request.shiftId() != null) {
            Shift shift = shiftRepository
                    .findById(request.shiftId())
                    .orElseThrow(
                            () -> new ShiftNotFoundException(request.shiftId())
                    );

            shiftAssignment.setShift(shift);
        }

        if (request.employeeId() != null) {
            shiftAssignment.setEmployeeId(request.employeeId());
        }

        if (request.attendanceRecordId() != null) {
            AttendanceRecord attendanceRecord = attendanceRecordRepository
                    .findById(request.attendanceRecordId())
                    .orElseThrow(
                            () -> new AttendanceRecordNotFoundException(request.attendanceRecordId())
                    );

            shiftAssignment.setAttendanceRecord(attendanceRecord);
        }

        return ShiftAssignmentResponse.from(
                repository.saveAndFlush(shiftAssignment)
        );
    }

    public void delete(UUID id){
        repository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public ShiftAssignmentResponse findById(UUID id) {
        return ShiftAssignmentResponse.from(getShiftAssignment(id));
    }

    @Transactional(readOnly = true)
    public PageResponse<ShiftAssignmentResponse> findAll(int page, int size) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("id").ascending()
        );

        Page<ShiftAssignment> records = repository.findAll(pageable);

        return PageResponse.from(
                records.map(ShiftAssignmentResponse::from)
        );
    }

    // endregion

    // region جست‌وجو بر اساس کارمند

    @Transactional(readOnly = true)
    public List<ShiftAssignment> findAllByEmployeeId(UUID employeeId){
        return repository.findAllByEmployeeId(employeeId);
    }

    @Transactional(readOnly = true)
    public List<ShiftAssignment> findAllByEmployeeIdAndWorkDateBetween(
            UUID employeeId,
            LocalDate startDate,
            LocalDate endDate) {
        return repository.findAllByEmployeeIdAndWorkDateBetween(employeeId, startDate, endDate);
    }

    @Transactional(readOnly = true)
    public List<ShiftAssignment> findAllByEmployeeIdAndWorkDate(
            UUID employeeId,
            LocalDate workDate) {
        return repository.findAllByEmployeeIdAndWorkDate(employeeId, workDate);
    }

    // endregion

    // region جست‌وجو بر اساس تاریخ

    @Transactional(readOnly = true)
    public List<ShiftAssignment> findAllByWorkDate(LocalDate workDate) {
        return repository.findAllByWorkDate(workDate);
    }

    @Transactional(readOnly = true)
    public List<ShiftAssignment> findAllByWorkDateBetween(
            LocalDate startDate,
            LocalDate endDate) {
        return repository.findAllByWorkDateBetween(startDate, endDate);
    }

    // endregion

    // region جست‌وجو بر اساس شیفت

    @Transactional(readOnly = true)
    public List<ShiftAssignment> findAllByShiftId(UUID shiftId) {
        return repository.findAllByShiftId(shiftId);
    }

    @Transactional(readOnly = true)
    public List<ShiftAssignment> findAllByShiftIdAndWorkDate(
            UUID shiftId,
            LocalDate workDate) {
        return repository.findAllByShiftIdAndWorkDate(shiftId, workDate);
    }

    // endregion

    // region بررسی وجود تخصیص

    @Transactional(readOnly = true)
    public boolean existsByEmployeeIdAndWorkDate(
            UUID employeeId,
            LocalDate workDate) {
        return repository.existsByEmployeeIdAndWorkDate(employeeId, workDate);
    }

    @Transactional(readOnly = true)
    public boolean existsByEmployeeIdAndWorkDateAndShiftId(
            UUID employeeId,
            LocalDate workDate,
            UUID shiftId) {
        return repository.existsByEmployeeIdAndWorkDateAndShiftId(employeeId, workDate, shiftId);
    }

    // endregion

    // region جست‌وجو بر اساس حضور و غیاب

    @Transactional(readOnly = true)
    public List<ShiftAssignment> findAllByAttendanceRecordIsNotNull() {
        return repository.findAllByAttendanceRecordIsNotNull();
    }

    @Transactional(readOnly = true)
    public List<ShiftAssignment> findAllByAttendanceRecordIsNull() {
        return repository.findAllByAttendanceRecordIsNull();
    }

    // endregion

    // region PRIVATE HELPER METHODS

    private ShiftAssignment getShiftAssignment(UUID id) {

        return repository.findById(id)
                .orElseThrow(
                        () -> new ShiftAssignmentNotFoundException(id)
                );
    }

    // endregion
}
