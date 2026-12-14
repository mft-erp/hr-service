package com.mftplus.hr.attendances.service;

import com.mftplus.hr.attendances.exception.ShiftAssignmentNotFoundException;
import com.mftplus.hr.attendances.model.LeaveRequest;
import com.mftplus.hr.attendances.model.ShiftAssignment;
import com.mftplus.hr.attendances.repository.LeaveRequestRepository;
import com.mftplus.hr.attendances.repository.ShiftAssignmentRepository;
import org.springframework.data.domain.PageRequest;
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

    public ShiftAssignmentService(ShiftAssignmentRepository repository) {
        this.repository = repository;
    }

    // endregion

    // region عملیات CRUD
    public void save(ShiftAssignment shiftAssignment){
        repository.save(shiftAssignment);
    }

    public List<ShiftAssignment> saveAll(Iterable<ShiftAssignment> shiftAssignments) {
        return repository.saveAll(shiftAssignments);
    }

    public void update(ShiftAssignment shiftAssignment){
        repository.save(shiftAssignment);
    }

    public List<ShiftAssignment> updateAll(Iterable<ShiftAssignment> shiftAssignments) {
        return repository.saveAll(shiftAssignments);
    }

    public void delete(UUID id){
        repository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public ShiftAssignment findById(UUID id) {
        return repository.findById(id).orElseThrow(
                () -> new ShiftAssignmentNotFoundException(id)
        );
    }

    @Transactional(readOnly = true)
    public List<ShiftAssignment> findAll() {
        return repository.findAll();
    }

    @Transactional(readOnly = true)
    public List<ShiftAssignment> findAllAndPaging(int page, int size) {
        return repository.findAll(PageRequest.of(page, size)).getContent();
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
}
