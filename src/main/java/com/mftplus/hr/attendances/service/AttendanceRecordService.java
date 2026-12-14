package com.mftplus.hr.attendances.service;

import com.mftplus.hr.attendances.enums.AttendanceStatus;
import com.mftplus.hr.attendances.exception.AttendanceRecordNotFoundException;
import com.mftplus.hr.attendances.model.AttendanceRecord;
import com.mftplus.hr.attendances.repository.AttendanceRecordRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

/**
 * سرویس مدیریت سوابق حضور و غیاب ({@link AttendanceRecord}).
 *
 * <p>عملیات ثبت، ویرایش، حذف و بازیابی سوابق ورود، خروج، مدت کارکرد، تأخیر و
 * اضافه‌کاری را فراهم می‌کند. این کلاس بدون حالت (stateless) است و عملیات
 * دیتابیس را به {@link AttendanceRecordRepository} می‌سپارد.
 *
 * <p>مدیریت تراکنش:
 * <ul>
 *   <li>همه متدها به‌صورت پیش‌فرض تراکنشی هستند ({@code @Transactional} روی کلاس).</li>
 *   <li>متدهایی که فقط می‌خوانند و داده‌ای تغییر نمی‌دهند با
 *       {@code @Transactional(readOnly = true)} علامت‌گذاری شده‌اند.</li>
 * </ul>
 *
 * @author siyavash-afeilyzadeh
 * @see AttendanceRecordRepository
 * @see AttendanceRecord
 * @since 1.0.0
 */
@Service
@Transactional
public class AttendanceRecordService {


    // region زیرساخت

    private AttendanceRecordRepository repository;

    public AttendanceRecordService(AttendanceRecordRepository repository) {
        this.repository = repository;
    }

    // endregion

    // region عملیات CRUD

    public void save(AttendanceRecord attendanceRecord) {
        repository.save(attendanceRecord);
    }

    public List<AttendanceRecord> saveAll(Iterable<AttendanceRecord> attendanceRecords) {
        return repository.saveAll(attendanceRecords);
    }

    public void update(AttendanceRecord attendanceRecord) {
        repository.save(attendanceRecord);
    }

    public List<AttendanceRecord> updateAll(Iterable<AttendanceRecord> attendanceRecords) {
        return repository.saveAll(attendanceRecords);
    }

    public void delete(UUID id) {
        repository.deleteById(id);
    }

    public void deleteAllById(Iterable<UUID> ids) {
        repository.deleteAllById(ids);
    }

    @Transactional(readOnly = true)
    public AttendanceRecord findById(UUID id) {
        return repository.findById(id).orElseThrow(
                () -> new AttendanceRecordNotFoundException(id)
        );
    }

    @Transactional(readOnly = true)
    public List<AttendanceRecord> findAll() {
        return repository.findAll();
    }

    @Transactional(readOnly = true)
    public List<AttendanceRecord> findAllAndPaging(int page, int size) {
        return repository.findAll(PageRequest.of(page, size)).getContent();
    }

    // endregion

    // region جست‌وجو بر اساس تاریخ

    @Transactional(readOnly = true)
    public List<AttendanceRecord> findAllByWorkDate(LocalDate date) {
        return repository.findAllByWorkDate(date);
    }

    @Transactional(readOnly = true)
    public List<AttendanceRecord> findAllByWorkDateBetween(
            LocalDate startDate,
            LocalDate endDate) {
        return repository.findAllByWorkDateBetween(startDate, endDate);
    }

    // endregion

    // region جست‌وجو بر اساس زمان ورود و خروج

    @Transactional(readOnly = true)
    public List<AttendanceRecord> findAllByWorkDateAndCheckInBefore(
            LocalDate date,
            Instant time) {
        return repository.findAllByWorkDateAndCheckInBefore(date, time);
    }

    @Transactional(readOnly = true)
    public List<AttendanceRecord> findAllByWorkDateAndCheckInAfter(
            LocalDate date,
            Instant time) {
        return repository.findAllByWorkDateAndCheckInAfter(date, time);
    }

    @Transactional(readOnly = true)
    public List<AttendanceRecord> findAllByWorkDateBetweenAndCheckInBefore(
            LocalDate startDate,
            LocalDate endDate,
            Instant time) {
        return repository
                .findAllByWorkDateBetweenAndCheckInBefore(
                        startDate, endDate, time);
    }

    @Transactional(readOnly = true)
    public List<AttendanceRecord> findAllByWorkDateBetweenAndCheckInAfter(
            LocalDate startDate,
            LocalDate endDate,
            Instant time) {
        return repository.findAllByWorkDateBetweenAndCheckInAfter(
                startDate, endDate, time);
    }

    @Transactional(readOnly = true)
    public List<AttendanceRecord> findAllByWorkDateAndCheckOutBefore(
            LocalDate date,
            Instant time) {
        return repository.findAllByWorkDateAndCheckOutBefore(date, time);
    }

    @Transactional(readOnly = true)
    public List<AttendanceRecord> findAllByWorkDateAndCheckOutAfter(
            LocalDate date,
            Instant time) {
        return repository.findAllByWorkDateAndCheckOutAfter(date, time);
    }

    @Transactional(readOnly = true)
    public List<AttendanceRecord> findAllByWorkDateBetweenAndCheckOutBefore(
            LocalDate startDate,
            LocalDate endDate,
            Instant time) {
        return repository.findAllByWorkDateBetweenAndCheckOutBefore(startDate, endDate, time);
    }

    @Transactional(readOnly = true)
    public List<AttendanceRecord> findAllByWorkDateBetweenAndCheckOutAfter(
            LocalDate startDate,
            LocalDate endDate,
            Instant time) {
        return repository.findAllByWorkDateBetweenAndCheckOutAfter(startDate, endDate, time);
    }

    // endregion

    // region جست‌وجو بر اساس کارمند

    @Transactional(readOnly = true)
    public List<AttendanceRecord> findAllByEmployeeIdAndWorkDate(
            UUID employeeId,
            LocalDate date) {
        return repository.findAllByEmployeeIdAndWorkDate(employeeId, date);
    }

    @Transactional(readOnly = true)
    public List<AttendanceRecord> findAllByEmployeeIdAndWorkDateBetween(
            UUID employeeId,
            LocalDate startDate,
            LocalDate endDate) {
        return repository.findAllByEmployeeIdAndWorkDateBetween(employeeId, startDate, endDate);
    }

    @Transactional(readOnly = true)
    public List<AttendanceRecord> findAllByEmployeeIdOrderByWorkDateDesc(UUID employeeId) {
        return repository.findAllByEmployeeIdOrderByWorkDateDesc(employeeId);
    }

    @Transactional(readOnly = true)
    public boolean existsByEmployeeIdAndWorkDate(
            UUID employeeId,
            LocalDate date) {
        return repository.existsByEmployeeIdAndWorkDate(employeeId, date);
    }

    // endregion

    // region جست‌وجوی زمان ورود و خروج یک کارمند

    @Transactional(readOnly = true)
    public List<AttendanceRecord> findAllByEmployeeIdAndWorkDateAndCheckInBefore(
            UUID employeeId,
            LocalDate date,
            Instant time) {
        return repository
                .findAllByEmployeeIdAndWorkDateAndCheckInBefore(
                        employeeId, date, time);
    }

    @Transactional(readOnly = true)
    public List<AttendanceRecord> findAllByEmployeeIdAndWorkDateAndCheckInAfter(
            UUID employeeId,
            LocalDate date,
            Instant time) {
        return repository
                .findAllByEmployeeIdAndWorkDateAndCheckInAfter(
                        employeeId, date, time);
    }

    @Transactional(readOnly = true)
    public List<AttendanceRecord> findAllByEmployeeIdAndWorkDateBetweenAndCheckInBefore(
            UUID employeeId,
            LocalDate startDate,
            LocalDate endDate,
            Instant time) {
        return repository
                .findAllByEmployeeIdAndWorkDateBetweenAndCheckInBefore(
                        employeeId, startDate, endDate, time);
    }

    @Transactional(readOnly = true)
    public List<AttendanceRecord> findAllByEmployeeIdAndWorkDateBetweenAndCheckInAfter(
            UUID employeeId,
            LocalDate startDate,
            LocalDate endDate,
            Instant time) {
        return repository
                .findAllByEmployeeIdAndWorkDateBetweenAndCheckInAfter(
                        employeeId, startDate, endDate, time);
    }

    @Transactional(readOnly = true)
    public List<AttendanceRecord> findAllByEmployeeIdAndWorkDateAndCheckOutBefore(
            UUID employeeId,
            LocalDate date,
            Instant time) {
        return repository.findAllByEmployeeIdAndWorkDateAndCheckOutBefore(employeeId, date, time);
    }

    @Transactional(readOnly = true)
    public List<AttendanceRecord> findAllByEmployeeIdAndWorkDateAndCheckOutAfter(
            UUID employeeId,
            LocalDate date,
            Instant time) {
        return repository.findAllByEmployeeIdAndWorkDateAndCheckOutAfter(employeeId, date, time);
    }

    @Transactional(readOnly = true)
    public List<AttendanceRecord> findAllByEmployeeIdAndWorkDateBetweenAndCheckOutBefore(
            UUID employeeId,
            LocalDate startDate,
            LocalDate endDate,
            Instant time) {
        return repository
                .findAllByEmployeeIdAndWorkDateBetweenAndCheckOutBefore(
                        employeeId, startDate, endDate, time);
    }

    @Transactional(readOnly = true)
    public List<AttendanceRecord> findAllByEmployeeIdAndWorkDateBetweenAndCheckOutAfter(
            UUID employeeId,
            LocalDate startDate,
            LocalDate endDate,
            Instant time) {
        return repository
                .findAllByEmployeeIdAndWorkDateBetweenAndCheckOutAfter(
                        employeeId, startDate, endDate, time);
    }

    // endregion

    // region جست‌وجو بر اساس وضعیت حضور و غیاب

    @Transactional(readOnly = true)
    public List<AttendanceRecord> findAllByStatus(AttendanceStatus status) {
        return repository.findAllByStatus(status);
    }

    @Transactional(readOnly = true)
    public List<AttendanceRecord> findAllByEmployeeIdAndStatus(
            UUID employeeId,
            AttendanceStatus status) {
        return repository.findAllByEmployeeIdAndStatus(employeeId, status);
    }

    @Transactional(readOnly = true)
    public List<AttendanceRecord> findAllByStatusAndWorkDate(
            AttendanceStatus status,
            LocalDate date) {
        return repository.findAllByStatusAndWorkDate(status, date);
    }

    @Transactional(readOnly = true)
    public List<AttendanceRecord> findAllByStatusAndWorkDateBetween(
            AttendanceStatus status,
            LocalDate startDate,
            LocalDate endDate) {
        return repository.findAllByStatusAndWorkDateBetween(status, startDate, endDate);
    }

    // endregion

    // region جست‌وجو بر اساس تخصیص شیفت

    @Transactional(readOnly = true)
    public List<AttendanceRecord> findAllByShiftAssignmentIsNull() {
        return repository.findAllByShiftAssignmentIsNull();
    }

    @Transactional(readOnly = true)
    public List<AttendanceRecord> findAllByShiftAssignmentId(UUID shiftAssignmentId) {
        return repository.findAllByShiftAssignmentId(shiftAssignmentId);
    }

    @Transactional(readOnly = true)
    public List<AttendanceRecord> findAllByEmployeeIdAndShiftAssignmentId(
            UUID employeeId,
            UUID shiftAssignmentId) {
        return repository.findAllByEmployeeIdAndShiftAssignmentId(employeeId, shiftAssignmentId);
    }

    @Transactional(readOnly = true)
    public List<AttendanceRecord> findAllByEmployeeIdAndShiftAssignmentIsNull(UUID employeeId) {
        return repository.findAllByEmployeeIdAndShiftAssignmentIsNull(employeeId);
    }

    // endregion

    // region جست‌وجو بر اساس تأخیر و اضافه‌کاری

    @Transactional(readOnly = true)
    public List<AttendanceRecord> findAllByLateMinutesGreaterThan(Integer minutes) {
        return repository.findAllByLateMinutesGreaterThan(minutes);
    }

    @Transactional(readOnly = true)
    public List<AttendanceRecord> findAllByWorkDateBetweenAndLateMinutesGreaterThan(
            LocalDate startDate,
            LocalDate endDate,
            Integer minutes) {
        return repository.findAllByWorkDateBetweenAndLateMinutesGreaterThan(startDate, endDate, minutes);
    }

    @Transactional(readOnly = true)
    public List<AttendanceRecord> findAllByEmployeeIdAndLateMinutesGreaterThan(
            UUID employeeId,
            Integer minutes) {
        return repository.findAllByEmployeeIdAndLateMinutesGreaterThan(employeeId, minutes);
    }

    @Transactional(readOnly = true)
    public List<AttendanceRecord> findAllByOvertimeMinutesGreaterThan(Integer minutes) {
        return repository.findAllByOvertimeMinutesGreaterThan(minutes);
    }

    @Transactional(readOnly = true)
    public List<AttendanceRecord> findAllByWorkDateBetweenAndOvertimeMinutesGreaterThan(
            LocalDate startDate,
            LocalDate endDate,
            Integer minutes) {
        return repository.findAllByWorkDateBetweenAndOvertimeMinutesGreaterThan(startDate, endDate, minutes);
    }

    @Transactional(readOnly = true)
    public List<AttendanceRecord> findAllByEmployeeIdAndOvertimeMinutesGreaterThan(
            UUID employeeId,
            Integer minutes) {
        return repository.findAllByEmployeeIdAndOvertimeMinutesGreaterThan(employeeId, minutes);
    }

    // endregion

    // region شناسایی سوابق تردد ناقص

    @Transactional(readOnly = true)
    public List<AttendanceRecord> findAllByCheckInIsNull() {
        return repository.findAllByCheckInIsNull();
    }

    @Transactional(readOnly = true)
    public List<AttendanceRecord> findAllByWorkDateBetweenAndCheckInIsNull(
            LocalDate startDate,
            LocalDate endDate) {
        return repository.findAllByWorkDateBetweenAndCheckInIsNull(startDate, endDate);
    }

    @Transactional(readOnly = true)
    public List<AttendanceRecord> findAllByCheckOutIsNull() {
        return repository.findAllByCheckOutIsNull();
    }

    @Transactional(readOnly = true)
    public List<AttendanceRecord> findAllByWorkDateBetweenAndCheckOutIsNull(
            LocalDate startDate,
            LocalDate endDate) {
        return repository.findAllByWorkDateBetweenAndCheckOutIsNull(startDate, endDate);
    }

    // endregion
}
