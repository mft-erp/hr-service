package com.mftplus.hr.attendances.service;

import com.mftplus.hr.attendances.dto.Shift.ShiftPatchRequest;
import com.mftplus.hr.attendances.dto.Shift.ShiftRequest;
import com.mftplus.hr.attendances.dto.Shift.ShiftResponse;
import com.mftplus.hr.attendances.exception.ShiftNotFoundException;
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

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * سرویس مدیریت شیفت‌ها ({@link Shift}).
 *
 * <p>  این کلاس عملیات مدیریتی مربوط به شیفت‌های کاری را انجام می‌دهد.
 * این کلاس بدون حالت (stateless) است و عملیات
 * دیتابیس را به {@link ShiftRepository} می‌سپارد.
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
 * @see ShiftRepository
 * @see Shift
 */
@Service
@Transactional
public class ShiftService {

    // region زیرساخت
    private final ShiftRepository repository;

    public ShiftService(ShiftRepository repository){
        this.repository = repository;
    }

    // endregion

    // region عملیات CRUD

    public ShiftResponse create(ShiftRequest request) {

        Shift shift = new Shift(
                request.name(),
                request.startTime(),
                request.endTime(),
                request.breakMinutes(),
                request.graceMinutes(),
                request.active(),
                List.of()
        );

        return ShiftResponse.from(
                repository.saveAndFlush(shift)
        );
    }

    public List<Shift> saveAll(Iterable<Shift> shifts) {
        return repository.saveAll(shifts);
    }

    public ShiftResponse update(UUID id, ShiftRequest request) {

        Shift shift = getShift(id);

        shift.setName(request.name());
        shift.setStartTime(request.startTime());
        shift.setEndTime(request.endTime());
        shift.setBreakMinutes(request.breakMinutes());
        shift.setGraceMinutes(request.graceMinutes());
        shift.setActive(request.active());

        return ShiftResponse.from(
                repository.saveAndFlush(shift)
        );
    }

    public List<Shift> updateAll(Iterable<Shift> shifts) {
        return repository.saveAll(shifts);
    }

    public ShiftResponse patch(UUID id, ShiftPatchRequest request) {

        Shift shift = getShift(id);

        if (request.name() != null) {
            shift.setName(request.name());
        }

        if (request.startTime() != null) {
            shift.setStartTime(request.startTime());
        }

        if (request.endTime() != null) {
            shift.setEndTime(request.endTime());
        }

        if (request.breakMinutes() != null) {
            shift.setBreakMinutes(request.breakMinutes());
        }

        if (request.graceMinutes() != null) {
            shift.setGraceMinutes(request.graceMinutes());
        }

        if (request.active() != null) {
            shift.setActive(request.active());
        }

        return ShiftResponse.from(
                repository.saveAndFlush(shift)
        );
    }

    public void delete(UUID id){
        repository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public ShiftResponse findById(UUID id) {
        return ShiftResponse.from(getShift(id));
    }

    @Transactional(readOnly = true)
    public PageResponse<ShiftResponse> findAll(int page, int size) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("id").ascending()
        );

        Page<Shift> records = repository.findAll(pageable);

        return PageResponse.from(
                records.map(ShiftResponse::from)
        );
    }

    // endregion

    // region جست‌وجو بر اساس عنوان

    @Transactional(readOnly = true)
    public Shift findByName(String name) {
        return repository.findByName(name).orElseThrow(
                () -> new ShiftNotFoundException(
                        "Shift with name " + name + " not found"
                )
        );
    }

    @Transactional(readOnly = true)
    public boolean existsByName(String name) {
        return repository.existsByName(name);
    }

    // endregion

    // region جست‌وجو بر اساس وضعیت

    @Transactional(readOnly = true)
    public List<Shift> findAllByIsActiveTrue(){
        return repository.findAllByActiveTrue();
    };

    @Transactional(readOnly = true)
    public List<Shift> findAllByIsActiveFalse() {
        return repository.findAllByActiveFalse();
    };

    @Transactional(readOnly = true)
    public boolean existsByNameAndIsActiveTrue(String name) {
        return repository.existsByNameAndActiveTrue(name);
    };

    // endregion

    // region جست‌وجو بر اساس تخصیص

    @Transactional(readOnly = true)
    public List<Shift> findAllByAssignmentsIsNotEmpty() {
        return repository.findAllByAssignmentsIsNotEmpty();
    }

    @Transactional(readOnly = true)
    public List<Shift> findAllByAssignmentsIsEmpty() {
        return repository.findAllByAssignmentsIsEmpty();
    }

    // endregion

    // region PRIVATE HELPER METHODS

    private Shift getShift(UUID id) {

        return repository.findById(id)
                .orElseThrow(
                        () -> new ShiftNotFoundException(id)
                );
    }

    // endregion
}
