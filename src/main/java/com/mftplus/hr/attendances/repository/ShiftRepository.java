package com.mftplus.hr.attendances.repository;

import com.mftplus.hr.attendances.model.Holiday;
import com.mftplus.hr.attendances.model.Shift;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * مخزن دسترسی و مدیریت اطلاعات شیفت‌های کاری تعریف‌شده در سیستم. ({@link Shift}).
 *
 * <p>قواعد مشترک همه متدهای جست‌وجو در این مخزن:
 * <ul>
 *   <li>متدهایی که {@link List} برمی‌گردانند، در صورت نبودن نتیجه لیست خالی
 *       برمی‌گردانند، نه {@code null}.</li>
 *   <li>پارامترها باید غیر {@code null} باشند.</li>
 * </ul>
 *
 * @author siyavash-afeilyzadeh
 * @since 1.0.0
 */
@Repository
public interface ShiftRepository extends JpaRepository<Shift, UUID> {

    // region جست‌وجو بر اساس عنوان

    Optional<Shift> findByName(String name);

    boolean existsByName(String name);

    // endregion

    // region جست‌وجو بر اساس وضعیت

    List<Shift> findAllByIsActiveTrue();

    List<Shift> findAllByIsActiveFalse();

    boolean existsByNameAndIsActiveTrue(String name);

    // endregion

    // region جست‌وجو بر اساس تخصیص

    List<Shift> findAllByAssignmentsIsNotEmpty();

    List<Shift> findAllByAssignmentsIsEmpty();

    // endregion
}
