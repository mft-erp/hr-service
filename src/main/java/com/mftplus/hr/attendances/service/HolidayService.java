package com.mftplus.hr.attendances.service;

import com.mftplus.hr.attendances.exception.HolidayNotFoundException;
import com.mftplus.hr.attendances.model.AttendanceRecord;
import com.mftplus.hr.attendances.model.Holiday;
import com.mftplus.hr.attendances.repository.AttendanceRecordRepository;
import com.mftplus.hr.attendances.repository.HolidayRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

/**
 * سرویس مدیریت روزهای تعطیل ({@link Holiday}).
 *
 * <p>این کلاس عملیات مدیریتی مربوط به روزهای تعطیل را انجام
 * می‌دهد. این کلاس بدون حالت (stateless) است و عملیات
 * دیتابیس را به {@link HolidayRepository} می‌سپارد.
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
 * @see HolidayRepository
 * @see Holiday
 */
@Service
@Transactional
public class HolidayService {

    // region زیرساخت

    private final HolidayRepository repository;

    public HolidayService(HolidayRepository repository) {
        this.repository = repository;
    }

    // endregion

    // region عملیات CRUD

    public void save(Holiday holiday) {
        repository.save(holiday);
    }

    public List<Holiday> saveAll(Iterable<Holiday> holidays) {
        return repository.saveAll(holidays);
    }

    public void update(Holiday holiday) {
        repository.save(holiday);
    }

    public List<Holiday> updateAll(Iterable<Holiday> holidays) {
        return repository.saveAll(holidays);
    }

    public void delete(UUID id) {
        repository.deleteById(id);
    }

    public void deleteAllById(Iterable<UUID> ids) {
        repository.deleteAllById(ids);
    }

    @Transactional(readOnly = true)
    public Holiday findById(UUID id) {
        return repository.findById(id).orElseThrow(
                () -> new HolidayNotFoundException(id)
        );
    }

    @Transactional(readOnly = true)
    public List<Holiday> findAll() {
        return repository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Holiday> findAllAndPaging(int page, int size) {
        return repository.findAll(PageRequest.of(page, size)).getContent();
    }

    // endregion

    // region جست‌وجو بر اساس تاریخ

    @Transactional(readOnly = true)
    public boolean existsByDate(LocalDate date) {
        return repository.existsByDate(date);
    }

    @Transactional(readOnly = true)
    public boolean existsByDateBetween(
            LocalDate startDate,
            LocalDate endDate) {
        return repository.existsByDateBetween(startDate, endDate);
    }

    @Transactional(readOnly = true)
    public List<Holiday> findAllByDate(LocalDate date) {
        return repository.findAllByDate(date);
    }

    @Transactional(readOnly = true)
    public List<Holiday> findAllByDateBetween(
            LocalDate startDate,
            LocalDate endDate) {
        return repository.findAllByDateBetween(startDate, endDate);
    }

    @Transactional(readOnly = true)
    public List<Holiday> findAllByOrderByDateAsc() {
        return repository.findAllByOrderByDateAsc();
    }

    @Transactional(readOnly = true)
    public List<Holiday> findAllByDateBetweenOrderByDateAsc(
            LocalDate startDate,
            LocalDate endDate) {
        return repository.findAllByDateBetweenOrderByDateAsc(startDate, endDate);
    }

    // endregion

    // region جست‌وجو بر اساس عنوان

    @Transactional(readOnly = true)
    public boolean existsByTitleIgnoreCase(String title) {
        return repository.existsByTitleIgnoreCase(title);
    }

    @Transactional(readOnly = true)
    public List<Holiday> findAllByTitle(String title) {
        return repository.findAllByTitle(title);
    }

    @Transactional(readOnly = true)
    public List<Holiday> findAllByTitleIgnoreCase(String title) {
        return repository.findAllByTitleIgnoreCase(title);
    }

    @Transactional(readOnly = true)
    public List<Holiday> findAllByTitleContaining(String title) {
        return repository.findAllByTitleContaining(title);
    }

    @Transactional(readOnly = true)
    public List<Holiday> findAllByTitleContainingIgnoreCase(String title) {
        return repository.findAllByTitleContainingIgnoreCase(title);
    }

    // endregion
}
