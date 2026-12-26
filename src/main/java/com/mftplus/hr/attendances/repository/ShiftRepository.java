package com.mftplus.hr.attendances.repository;

import com.mftplus.hr.attendances.model.Shift;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

/**
 * مخزن دسترسی و مدیریت اطلاعات شیفت‌های کاری تعریف‌شده در سیستم.
 *
 * <p>امکان جست‌وجو و بازیابی شیفت‌ها را بر اساس عنوان،
 * وضعیت فعال بودن و داشتن تخصیص فراهم می‌کند.</p>
 *
 * @author siyavash-afeilyzadeh
 * @see Shift
 * @since 1.0.0
 */
@Repository
public interface ShiftRepository extends JpaRepository<Shift, UUID> {

    // region جست‌وجو بر اساس عنوان

    Optional<Shift> findByName(String name);

    boolean existsByName(String name);

    // endregion

    // region جست‌وجو بر اساس وضعیت

    Page<Shift> findAllByActiveTrue(Pageable pageable);

    Page<Shift> findAllByActiveFalse(Pageable pageable);

    boolean existsByNameAndActiveTrue(String name);

    // endregion

    // region جست‌وجو بر اساس تخصیص

    Page<Shift> findAllByAssignmentsIsNotEmpty(Pageable pageable);

    Page<Shift> findAllByAssignmentsIsEmpty(Pageable pageable);

    // endregion

}