package com.mftplus.hr.attendances.service;

import com.mftplus.hr.attendances.dto.request.HolidayPatchRequest;
import com.mftplus.hr.attendances.dto.request.HolidayRequest;
import com.mftplus.hr.attendances.dto.response.HolidayResponse;
import com.mftplus.hr.attendances.exception.HolidayNotFoundException;
import com.mftplus.hr.attendances.mapper.HolidayMapper;
import com.mftplus.hr.attendances.model.Holiday;
import com.mftplus.hr.attendances.repository.HolidayRepository;
import com.mftplus.hr.core.dto.PageResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

/**
 * سرویس مدیریت روزهای تعطیل.
 *
 * <p>عملیات ثبت، ویرایش، حذف و بازیابی روزهای تعطیل را فراهم می‌کند.
 * مدیریت اطلاعات تعطیلات و عملیات مرتبط با آن در این سرویس انجام می‌شود.</p>
 *
 * @author siyavash-afeilyzadeh
 * @see HolidayRepository
 * @see HolidayMapper
 * @see Holiday
 * @since 1.0.0
 */
@Service
@Transactional
public class HolidayService {

    // region زیرساخت

    private final HolidayRepository repository;
    private final HolidayMapper mapper;

    public HolidayService(
            HolidayRepository repository,
            HolidayMapper mapper
    ) {
        this.repository = repository;
        this.mapper = mapper;
    }

    // endregion

    // region عملیات CRUD

    public HolidayResponse create(HolidayRequest request) {

        Holiday holiday = mapper.toEntity(request);

        return mapper.toDto(
                repository.saveAndFlush(holiday)
        );
    }

    public List<HolidayResponse> saveAll(
            Iterable<Holiday> holidays
    ) {
        return mapper.toResponseList(
                repository.saveAll(holidays)
        );
    }

    public HolidayResponse update(
            UUID id,
            HolidayRequest request
    ) {

        Holiday holiday = getHoliday(id);

        holiday.setDate(request.date());
        holiday.setTitle(request.title());

        return mapper.toDto(
                repository.saveAndFlush(holiday)
        );
    }

    public List<HolidayResponse> updateAll(
            Iterable<Holiday> holidays
    ) {
        return mapper.toResponseList(
                repository.saveAll(holidays)
        );
    }

    public HolidayResponse patch(
            UUID id,
            HolidayPatchRequest request
    ) {

        Holiday holiday = getHoliday(id);

        mapper.updateEntity(request, holiday);

        return mapper.toDto(
                repository.saveAndFlush(holiday)
        );
    }

    public void delete(UUID id) {

        Holiday holiday = getHoliday(id);

        holiday.setDeleted(true);
        holiday.setDeletedAt(Instant.now());
    }

    public void deleteAllById(Iterable<UUID> ids) {

        for (UUID id : ids) {

            Holiday holiday = getHoliday(id);

            holiday.setDeleted(true);
            holiday.setDeletedAt(Instant.now());
        }
    }

    @Transactional(readOnly = true)
    public HolidayResponse findById(UUID id) {
        return mapper.toDto(getHoliday(id));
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
                records.map(mapper::toDto)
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
            LocalDate endDate
    ) {
        return repository.existsByDateBetween(startDate, endDate);
    }

    @Transactional(readOnly = true)
    public PageResponse<HolidayResponse> findAllByDate(
            LocalDate date,
            int page,
            int size
    ) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("date").ascending()
        );

        Page<Holiday> holidays = repository.findAllByDate(
                date,
                pageable
        );

        return PageResponse.from(
                holidays.map(mapper::toDto)
        );
    }

    @Transactional(readOnly = true)
    public PageResponse<HolidayResponse> findAllByDateBetween(
            LocalDate startDate,
            LocalDate endDate,
            int page,
            int size
    ) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("date").ascending()
        );

        Page<Holiday> holidays = repository.findAllByDateBetween(
                startDate,
                endDate,
                pageable
        );

        return PageResponse.from(
                holidays.map(mapper::toDto)
        );
    }

    @Transactional(readOnly = true)
    public PageResponse<HolidayResponse> findAllByOrderByDateAsc(
            int page,
            int size
    ) {

        Pageable pageable = PageRequest.of(page, size);

        Page<Holiday> holidays = repository.findAllByOrderByDateAsc(
                pageable
        );

        return PageResponse.from(
                holidays.map(mapper::toDto)
        );
    }

    @Transactional(readOnly = true)
    public PageResponse<HolidayResponse> findAllByDateBetweenOrderByDateAsc(
            LocalDate startDate,
            LocalDate endDate,
            int page,
            int size
    ) {

        Pageable pageable = PageRequest.of(page, size);

        Page<Holiday> holidays = repository.findAllByDateBetweenOrderByDateAsc(
                startDate,
                endDate,
                pageable
        );

        return PageResponse.from(
                holidays.map(mapper::toDto)
        );
    }

    // endregion

    // region جست‌وجو بر اساس عنوان

    @Transactional(readOnly = true)
    public boolean existsByTitleIgnoreCase(String title) {
        return repository.existsByTitleIgnoreCase(title);
    }

    @Transactional(readOnly = true)
    public PageResponse<HolidayResponse> findAllByTitle(
            String title,
            int page,
            int size
    ) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("date").ascending()
        );

        Page<Holiday> holidays = repository.findAllByTitle(
                title,
                pageable
        );

        return PageResponse.from(
                holidays.map(mapper::toDto)
        );
    }

    @Transactional(readOnly = true)
    public PageResponse<HolidayResponse> findAllByTitleIgnoreCase(
            String title,
            int page,
            int size
    ) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("date").ascending()
        );

        Page<Holiday> holidays = repository.findAllByTitleIgnoreCase(
                title,
                pageable
        );

        return PageResponse.from(
                holidays.map(mapper::toDto)
        );
    }

    @Transactional(readOnly = true)
    public PageResponse<HolidayResponse> findAllByTitleContaining(
            String title,
            int page,
            int size
    ) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("date").ascending()
        );

        Page<Holiday> holidays = repository.findAllByTitleContaining(
                title,
                pageable
        );

        return PageResponse.from(
                holidays.map(mapper::toDto)
        );
    }

    @Transactional(readOnly = true)
    public PageResponse<HolidayResponse> findAllByTitleContainingIgnoreCase(
            String title,
            int page,
            int size
    ) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("date").ascending()
        );

        Page<Holiday> holidays = repository.findAllByTitleContainingIgnoreCase(
                title,
                pageable
        );

        return PageResponse.from(
                holidays.map(mapper::toDto)
        );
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