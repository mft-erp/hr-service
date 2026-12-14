package com.mftplus.hr.attendances.repository;

import com.mftplus.hr.attendances.model.Holiday;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

/**
 * مخزن دسترسی و مدیریت اطلاعات تعطیلات رسمی و غیررسمی سیستم. ({@link Holiday}).
 *
 * <p>قواعد مشترک همه متدهای جست‌وجو در این مخزن:
 * <ul>
 *   <li>{@code Between} هر دو سر بازه را شامل می‌شود (بازه بسته).</li>
 *   <li>متدهایی که {@link List} برمی‌گردانند، در صورت نبودن نتیجه لیست خالی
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
            LocalDate endDate);

    List<Holiday> findAllByDate(LocalDate date);

    List<Holiday> findAllByDateBetween(
            LocalDate startDate,
            LocalDate endDate);

    List<Holiday> findAllByOrderByDateAsc();

    List<Holiday> findAllByDateBetweenOrderByDateAsc(
            LocalDate startDate,
            LocalDate endDate);

    // endregion

    // region جست‌وجو بر اساس عنوان

    boolean existsByTitleIgnoreCase(String title);

    List<Holiday> findAllByTitle(String title);

    List<Holiday> findAllByTitleIgnoreCase(String title);

    List<Holiday> findAllByTitleContaining(String title);

    List<Holiday> findAllByTitleContainingIgnoreCase(String title);

    // endregion
}
