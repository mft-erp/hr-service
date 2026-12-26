
package com.mftplus.hr.attendances.repository;

import com.mftplus.hr.attendances.model.Holiday;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.UUID;

/**
 * مخزن دسترسی و مدیریت اطلاعات تعطیلات رسمی و غیررسمی سیستم. ({@link Holiday}).
 *
 * <p>قواعد مشترک همه متدهای جست‌وجو در این مخزن:
 * <ul>
 *   <li>{@code Between} هر دو سر بازه را شامل می‌شود (بازه بسته).</li>
 *   <li>متدهای صفحه‌بندی‌شده در صورت نبودن نتیجه، صفحه‌ای با محتوای خالی
 *       برمی‌گردانند، نه {@code null}.</li>
 *   <li>پارامترها باید غیر {@code null} باشند.</li>
 * </ul>
 *
 * @author siyavash-afeilyzadeh
 * @since 1.0.0
 */
@Repository
public interface HolidayRepository extends JpaRepository<Holiday, UUID> {

    // region جست‌وجو بر اساس تاریخ

    boolean existsByDate(LocalDate date);

    boolean existsByDateBetween(
            LocalDate startDate,
            LocalDate endDate
    );

    Page<Holiday> findAllByDate(
            LocalDate date,
            Pageable pageable
    );

    Page<Holiday> findAllByDateBetween(
            LocalDate startDate,
            LocalDate endDate,
            Pageable pageable
    );

    Page<Holiday> findAllByOrderByDateAsc(Pageable pageable);

    Page<Holiday> findAllByDateBetweenOrderByDateAsc(
            LocalDate startDate,
            LocalDate endDate,
            Pageable pageable
    );

    // endregion

    // region جست‌وجو بر اساس عنوان

    boolean existsByTitleIgnoreCase(String title);

    Page<Holiday> findAllByTitle(
            String title,
            Pageable pageable
    );

    Page<Holiday> findAllByTitleIgnoreCase(
            String title,
            Pageable pageable
    );

    Page<Holiday> findAllByTitleContaining(
            String title,
            Pageable pageable
    );

    Page<Holiday> findAllByTitleContainingIgnoreCase(
            String title,
            Pageable pageable
    );

    // endregion
}
