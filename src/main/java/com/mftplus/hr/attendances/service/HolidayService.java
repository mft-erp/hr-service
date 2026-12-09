package com.mftplus.hr.attendances.service;

import com.mftplus.hr.attendances.exception.HolidayNotFoundException;
import com.mftplus.hr.attendances.model.Holiday;
import com.mftplus.hr.attendances.repository.HolidayRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

/**
 * این کلاس عملیات مدیریتی مربوط به روزهای تعطیل را انجام می‌دهد.
 * شامل ثبت، ویرایش، حذف و بازیابی تاریخ و عنوان روزهای تعطیل است.
 * Note: @Transactional(readOnly = true) -->
 *  برای متدهایی که فقط اطلاعات رو از دیتابیس می‌خونن و هیچ تغییری در داده‌ها ایجاد نمی‌کنن
 */
@Service
@Transactional
public class HolidayService {

    // ====================== فیلدهای داخلی ======================

    // مخزن دسترسی و مدیریت اطلاعات روزهای تعطیل
    private final HolidayRepository repository;

    // ====================== سازنده کلاس ======================

    // مقداردهی مخزن اطلاعات روزهای تعطیل
    public HolidayService(HolidayRepository repository) {
        this.repository = repository;
    }

    // ====================== عملیات CRUD ======================

    // ثبت اطلاعات روزهای تعطیل
    public void save(Holiday holiday) {
        repository.save(holiday);
    }

    // ویرایش اطلاعات روزهای تعطیل
    public void update(Holiday holiday) {
        repository.save(holiday);
    }

    // حذف روزهای تعطیل بر اساس شناسه
    public void delete(UUID id) {
        repository.deleteById(id);
    }

    // جست‌وجوی روز تعطیل بر اساس شناسه
    @Transactional(readOnly = true)
    public Holiday findById(UUID id) {
        return repository.findById(id).orElseThrow(
                () -> new HolidayNotFoundException(id)
        );
    }

    // جست‌وجوی کل روزهای تعطیل
    @Transactional(readOnly = true)
    public List<Holiday> findAll() {
        return repository.findAll();
    }

    // ====================== جست‌وجو بر اساس تاریخ ======================

    // بررسی وجود تعطیلی در روز مورد نظر
    @Transactional(readOnly = true)
    public boolean existsByDate(LocalDate date) {
        return repository.existsByDate(date);
    }

    // بررسی وجود تعطیلی در بازه زمانی مشخص
    @Transactional(readOnly = true)
    public boolean existsByDateBetween(
            LocalDate startDate,
            LocalDate endDate) {
        return repository.existsByDateBetween(startDate, endDate);
    }

    // دریافت تعطیلات یک روز
    @Transactional(readOnly = true)
    public List<Holiday> findAllByDate(LocalDate date) {
        return repository.findAllByDate(date);
    }

    // دریافت تعطیلات یک بازه زمانی
    @Transactional(readOnly = true)
    public List<Holiday> findAllByDateBetween(
            LocalDate startDate,
            LocalDate endDate) {
        return repository.findAllByDateBetween(startDate, endDate);
    }

    // دریافت تعطیلات بر اساس ترتیب تاریخ
    @Transactional(readOnly = true)
    public List<Holiday> findAllByOrderByDateAsc() {
        return repository.findAllByOrderByDateAsc();
    }

    // دریافت تعطیلات یک بازه زمانی بر اساس ترتیب تاریخ
    @Transactional(readOnly = true)
    public List<Holiday> findAllByDateBetweenOrderByDateAsc(
            LocalDate startDate,
            LocalDate endDate) {
        return repository.findAllByDateBetweenOrderByDateAsc(startDate, endDate);
    }

    // ====================== جست‌وجو بر اساس عنوان ======================

    // بررسی وجود تعطیلی با عنوان مشخص
    @Transactional(readOnly = true)
    public boolean existsByTitleIgnoreCase(String title) {
        return repository.existsByTitleIgnoreCase(title);
    }

    // جست‌وجوی تعطیلات بر اساس عنوان دقیق
    @Transactional(readOnly = true)
    public List<Holiday> findAllByTitle(String title) {
        return repository.findAllByTitle(title);
    }

    // جست‌وجوی تعطیلات بر اساس عنوان بدون حساسیت به حروف بزرگ و کوچک
    @Transactional(readOnly = true)
    public List<Holiday> findAllByTitleIgnoreCase(String title) {
        return repository.findAllByTitleIgnoreCase(title);
    }

    // جست‌وجوی تعطیلات بر اساس بخشی از عنوان
    @Transactional(readOnly = true)
    public List<Holiday> findAllByTitleContaining(String title) {
        return repository.findAllByTitleContaining(title);
    }

    // جست‌وجوی تعطیلات بر اساس بخشی از عنوان بدون حساسیت به حروف بزرگ و کوچک
    @Transactional(readOnly = true)
    public List<Holiday> findAllByTitleContainingIgnoreCase(String title) {
        return repository.findAllByTitleContainingIgnoreCase(title);
    }

}
