package com.mftplus.hr.attendances.service;

import com.mftplus.hr.attendances.exception.ShiftNotFoundException;
import com.mftplus.hr.attendances.model.Shift;
import com.mftplus.hr.attendances.repository.ShiftRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * این کلاس عملیات مدیریتی مربوط به شیفت‌های کاری را انجام می‌دهد.
 * شامل ثبت، ویرایش، حذف و بازیابی اطلاعات شیفت‌ها و وضعیت فعالیت آن‌ها است.
 * Note: @Transactional(readOnly = true) -->
 * برای متدهایی که فقط اطلاعات رو از دیتابیس می‌خونن و هیچ تغییری در داده‌ها ایجاد نمی‌کنن
 */
@Service
@Transactional
public class ShiftService {

    // ====================== فیلدهای داخلی ======================

    // مخزن دسترسی و مدیریت اطلاعات شیفت‌ها
    private final ShiftRepository repository;

    // ====================== سازنده کلاس ======================

    // مقداردهی مخزن اطلاعات شیفت‌ها
    public ShiftService(ShiftRepository repository){
        this.repository = repository;
    }

    // ====================== عملیات CRUD ======================

    // ثبت اطلاعات شیفت
    public void save(Shift shift){
        repository.save(shift);
    }

    // ویرایش اطلاعات شیفت
    public void update(Shift shift){
        repository.save(shift);
    }

    // حذف شیفت بر اساس شناسه
    public void delete(UUID id){
        repository.deleteById(id);
    }

    // جست‌وجوی شیفت بر اساس شناسه
    @Transactional(readOnly = true)
    public Shift findById(UUID id) {
        return repository.findById(id).orElseThrow(
                () -> new ShiftNotFoundException(id)
        );
    }

    // جست‌وجوی کل شیفت ها
    @Transactional(readOnly = true)
    public List<Shift> findAll() {
        return repository.findAll();
    }

    // ====================== جست‌وجو بر اساس عنوان ======================

    // بررسی وجود شیفت با عنوان
    @Transactional(readOnly = true)
    public Shift findByName(String name) {
        return repository.findByName(name).orElseThrow(
                () -> new ShiftNotFoundException(
                        "Shift with name " + name + " not found"
                )
        );
    }

    // بررسی وجود شیفت با عنوان
    @Transactional(readOnly = true)
    public boolean existsByName(String name) {
        return repository.existsByName(name);
    }

    // ====================== جست‌وجو بر اساس وضعیت ======================

    // دریافت فهرست شیفت‌های فعال
    @Transactional(readOnly = true)
    public List<Shift> findAllByIsActiveTrue(){
        return repository.findAllByIsActiveTrue();
    };

    // دریافت فهرست شیفت‌های غیرفعال
    @Transactional(readOnly = true)
    public List<Shift> findAllByIsActiveFalse() {
        return repository.findAllByIsActiveFalse();
    };

    // بررسی وجود شیفت فعال با عنوان
    @Transactional(readOnly = true)
    public boolean existsByNameAndIsActiveTrue(String name) {
        return repository.existsByNameAndIsActiveTrue(name);
    };

    // ====================== جست‌وجو بر اساس تخصیص ======================

    // دریافت شیفت‌های تخصیص‌یافته به کارکنان
    @Transactional(readOnly = true)
    public List<Shift> findAllByAssignmentsIsNotEmpty() {
        return repository.findAllByAssignmentsIsNotEmpty();
    }

    // دریافت شیفت‌های بدون تخصیص
    @Transactional(readOnly = true)
    public List<Shift> findAllByAssignmentsIsEmpty() {
        return repository.findAllByAssignmentsIsEmpty();
    }
}
