package com.mftplus.hr.attendances.service;

import com.mftplus.hr.attendances.exception.ShiftNotFoundException;
import com.mftplus.hr.attendances.model.Shift;
import com.mftplus.hr.attendances.model.ShiftAssignment;
import com.mftplus.hr.attendances.repository.ShiftAssignmentRepository;
import com.mftplus.hr.attendances.repository.ShiftRepository;
import org.springframework.data.domain.PageRequest;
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

    public void save(Shift shift){
        repository.save(shift);
    }

    public List<Shift> saveAll(Iterable<Shift> shifts) {
        return repository.saveAll(shifts);
    }

    public void update(Shift shift){
        repository.save(shift);
    }

    public List<Shift> updateAll(Iterable<Shift> shifts) {
        return repository.saveAll(shifts);
    }

    public void delete(UUID id){
        repository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public Shift findById(UUID id) {
        return repository.findById(id).orElseThrow(
                () -> new ShiftNotFoundException(id)
        );
    }

    @Transactional(readOnly = true)
    public List<Shift> findAll() {
        return repository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Shift> findAllAndPaging(int page, int size) {
        return repository.findAll(PageRequest.of(page, size)).getContent();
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
        return repository.findAllByIsActiveTrue();
    };

    @Transactional(readOnly = true)
    public List<Shift> findAllByIsActiveFalse() {
        return repository.findAllByIsActiveFalse();
    };

    @Transactional(readOnly = true)
    public boolean existsByNameAndIsActiveTrue(String name) {
        return repository.existsByNameAndIsActiveTrue(name);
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
}
