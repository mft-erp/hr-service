package com.mftplus.hr.attendances.service;

import com.mftplus.hr.attendances.dto.request.HolidayPatchRequest;
import com.mftplus.hr.attendances.dto.request.HolidayRequest;
import com.mftplus.hr.attendances.dto.response.HolidayResponse;
import com.mftplus.hr.attendances.exception.HolidayNotFoundException;
import com.mftplus.hr.attendances.model.Holiday;
import com.mftplus.hr.attendances.repository.HolidayRepository;
import com.mftplus.hr.core.dto.PageResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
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

    public HolidayResponse create(HolidayRequest request) {

        Holiday holiday = new Holiday(
                request.date(),
                request.title()
        );

        return HolidayResponse.from(
                repository.saveAndFlush(holiday)
        );
    }

    public List<Holiday> saveAll(Iterable<Holiday> holidays) {
        return repository.saveAll(holidays);
    }

    public HolidayResponse update(UUID id, HolidayRequest request) {

        Holiday holiday = getHoliday(id);

        holiday.setDate(request.date());
        holiday.setTitle(request.title());

        return HolidayResponse.from(
                repository.saveAndFlush(holiday)
        );
    }

    public List<Holiday> updateAll(Iterable<Holiday> holidays) {
        return repository.saveAll(holidays);
    }

    public HolidayResponse patch(UUID id, HolidayPatchRequest request) {

        Holiday holiday = getHoliday(id);

        if(request.date() != null) {
            holiday.setDate(request.date());
        }
        if(request.title() != null) {
            holiday.setTitle(request.title());
        }

        return HolidayResponse.from(
                repository.saveAndFlush(holiday)
        );
    }

    public void delete(UUID id) {
        repository.deleteById(id);
    }

    public void deleteAllById(Iterable<UUID> ids) {
        repository.deleteAllById(ids);
    }

    @Transactional(readOnly = true)
    public HolidayResponse findById(UUID id) {
        return HolidayResponse.from(getHoliday(id));
    }

    @Transactional(readOnly = true)
    public PageResponse<HolidayResponse> findAll(int page, int size) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("id").ascending()
        );

        Page<Holiday> records = repository.findAll(pageable);

        return PageResponse.from(
                records.map(HolidayResponse::from)
        );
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

    // region PRIVATE HELPER METHODS

    private Holiday getHoliday(UUID id) {

        return repository.findById(id)
                .orElseThrow(
                        () -> new HolidayNotFoundException(id)
                );
    }

    // endregion
}
