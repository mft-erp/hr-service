package com.mftplus.hr.attendances.repository;

import com.mftplus.hr.attendances.model.Holiday;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

/**
 * مخزن دسترسی و مدیریت اطلاعات تعطیلات رسمی و غیررسمی سیستم.
 */
@Repository
public interface HolidayRepository extends JpaRepository<Holiday, UUID> {

    // ====================== جست‌وجو بر اساس تاریخ ======================

    // بررسی وجود تعطیلی در روز مورد نظر
    boolean existsByDate(LocalDate date);

    // بررسی وجود تعطیلی در بازه زمانی مشخص
    boolean existsByDateBetween(
            LocalDate startDate,
            LocalDate endDate);

    // دریافت تعطیلات یک روز
    List<Holiday> findAllByDate(LocalDate date);

    // دریافت تعطیلات یک بازه زمانی
    List<Holiday> findAllByDateBetween(
            LocalDate startDate,
            LocalDate endDate);

    // دریافت تعطیلات بر اساس ترتیب تاریخ
    List<Holiday> findAllByOrderByDateAsc();

    // دریافت تعطیلات یک بازه زمانی بر اساس ترتیب تاریخ
    List<Holiday> findAllByDateBetweenOrderByDateAsc(
            LocalDate startDate,
            LocalDate endDate);

    // ====================== جست‌وجو بر اساس عنوان ======================

    // بررسی وجود تعطیلی با عنوان مشخص
    boolean existsByTitleIgnoreCase(String title);

    // جست‌وجوی تعطیلات بر اساس عنوان دقیق
    List<Holiday> findAllByTitle(String title);

    // جست‌وجوی تعطیلات بر اساس عنوان بدون حساسیت به حروف بزرگ و کوچک
    List<Holiday> findAllByTitleIgnoreCase(String title);

    // جست‌وجوی تعطیلات بر اساس بخشی از عنوان
    List<Holiday> findAllByTitleContaining(String title);

    // جست‌وجوی تعطیلات بر اساس بخشی از عنوان بدون حساسیت به حروف بزرگ و کوچک
    List<Holiday> findAllByTitleContainingIgnoreCase(String title);

}
