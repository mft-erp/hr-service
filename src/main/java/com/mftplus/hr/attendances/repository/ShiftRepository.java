package com.mftplus.hr.attendances.repository;

import com.mftplus.hr.attendances.model.Shift;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * مخزن دسترسی و مدیریت اطلاعات شیفت‌های کاری تعریف‌شده در سیستم.
 */
@Repository
public interface ShiftRepository extends JpaRepository<Shift, UUID> {

    // ====================== جست‌وجو بر اساس عنوان ======================

    // جست‌وجوی شیفت با عنوان
    Optional<Shift> findByName(String name);

    // بررسی وجود شیفت با عنوان
    boolean existsByName(String name);


    // ====================== جست‌وجو بر اساس وضعیت ======================

    // دریافت فهرست شیفت‌های فعال
    List<Shift> findAllByIsActiveTrue();

    // دریافت فهرست شیفت‌های غیرفعال
    List<Shift> findAllByIsActiveFalse();

    // بررسی وجود شیفت فعال با عنوان
    boolean existsByNameAndIsActiveTrue(String name);


    // ====================== جست‌وجو بر اساس تخصیص ======================

    // دریافت شیفت‌های تخصیص‌یافته به کارکنان
    List<Shift> findAllByAssignmentsIsNotEmpty();

    // دریافت شیفت‌های بدون تخصیص
    List<Shift> findAllByAssignmentsIsEmpty();

    List<Shift> id(UUID id);
}
