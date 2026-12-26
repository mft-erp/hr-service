package com.mftplus.hr.attendances.service;

import com.mftplus.hr.attendances.dto.request.ShiftPatchRequest;
import com.mftplus.hr.attendances.dto.request.ShiftRequest;
import com.mftplus.hr.attendances.dto.response.ShiftResponse;
import com.mftplus.hr.attendances.exception.ShiftNotFoundException;
import com.mftplus.hr.attendances.mapper.ShiftMapper;
import com.mftplus.hr.attendances.model.Shift;
import com.mftplus.hr.attendances.repository.ShiftRepository;
import com.mftplus.hr.core.dto.PageResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

/**
 * سرویس مدیریت شیفت‌های کاری.
 *
 * <p>عملیات ثبت، ویرایش، حذف و بازیابی شیفت‌های کاری را فراهم می‌کند.
 * مدیریت اطلاعات شیفت‌ها از طریق ShiftRepository انجام می‌شود.</p>
 *
 * @author siyavash-afeilyzadeh
 * @see ShiftRepository
 * @see ShiftMapper
 * @see Shift
 * @since 1.0.0
 */
@Service
@Transactional
public class ShiftService {

    // region زیرساخت

    private final ShiftRepository repository;
    private final ShiftMapper mapper;

    public ShiftService(
            ShiftRepository repository,
            ShiftMapper mapper
    ) {
        this.repository = repository;
        this.mapper = mapper;
    }

    // endregion

    // region عملیات CRUD

    public ShiftResponse create(ShiftRequest request) {
        Shift shift = mapper.toEntity(request);

        return mapper.toDto(
                repository.saveAndFlush(shift)
        );
    }

    public List<ShiftResponse> saveAll(List<ShiftRequest> requests) {
        List<Shift> shifts = mapper.toEntityList(requests);

        return mapper.toResponseList(
                repository.saveAll(shifts)
        );
    }

    public ShiftResponse update(UUID id, ShiftRequest request) {
        Shift shift = getShift(id);

        shift.setName(request.name());
        shift.setStartTime(request.startTime());
        shift.setEndTime(request.endTime());
        shift.setBreakMinutes(request.breakMinutes());
        shift.setGraceMinutes(request.graceMinutes());
        shift.setActive(request.active());

        return mapper.toDto(
                repository.saveAndFlush(shift)
        );
    }

    public List<ShiftResponse> updateAll(List<ShiftRequest> requests) {
        List<Shift> shifts = mapper.toEntityList(requests);

        return mapper.toResponseList(
                repository.saveAll(shifts)
        );
    }

    public ShiftResponse patch(UUID id, ShiftPatchRequest request) {
        Shift shift = getShift(id);

        mapper.updateEntity(request, shift);

        return mapper.toDto(
                repository.saveAndFlush(shift)
        );
    }

    public void delete(UUID id) {
        Shift shift = getShift(id);

        shift.setDeleted(true);
        shift.setDeletedAt(Instant.now());
    }

    @Transactional(readOnly = true)
    public ShiftResponse findById(UUID id) {
        return mapper.toDto(getShift(id));
    }

    @Transactional(readOnly = true)
    public PageResponse<ShiftResponse> findAll(int page, int size) {
        Page<Shift> shifts = repository.findAll(
                PageRequest.of(
                        page,
                        size,
                        Sort.by("id").ascending()
                )
        );

        return PageResponse.from(
                shifts.map(mapper::toDto)
        );
    }

    // endregion

    // region جست‌وجو بر اساس عنوان

    @Transactional(readOnly = true)
    public ShiftResponse findByName(String name) {
        Shift shift = repository.findByName(name)
                .orElseThrow(() ->
                        new ShiftNotFoundException(
                                "Shift with name " + name + " not found"
                        )
                );

        return mapper.toDto(shift);
    }

    @Transactional(readOnly = true)
    public boolean existsByName(String name) {
        return repository.existsByName(name);
    }

    // endregion

    // region جست‌وجو بر اساس وضعیت

    @Transactional(readOnly = true)
    public PageResponse<ShiftResponse> findAllByActiveTrue(int page, int size) {
        Page<Shift> shifts = repository.findAllByActiveTrue(
                PageRequest.of(
                        page,
                        size,
                        Sort.by("id").ascending()
                )
        );

        return PageResponse.from(
                shifts.map(mapper::toDto)
        );
    }

    @Transactional(readOnly = true)
    public PageResponse<ShiftResponse> findAllByActiveFalse(int page, int size) {
        Page<Shift> shifts = repository.findAllByActiveFalse(
                PageRequest.of(
                        page,
                        size,
                        Sort.by("id").ascending()
                )
        );

        return PageResponse.from(
                shifts.map(mapper::toDto)
        );
    }

    @Transactional(readOnly = true)
    public boolean existsByNameAndActiveTrue(String name) {
        return repository.existsByNameAndActiveTrue(name);
    }

    // endregion

    // region جست‌وجو بر اساس تخصیص

    @Transactional(readOnly = true)
    public PageResponse<ShiftResponse> findAllByAssignmentsIsNotEmpty(
            int page,
            int size
    ) {
        Page<Shift> shifts = repository.findAllByAssignmentsIsNotEmpty(
                PageRequest.of(
                        page,
                        size,
                        Sort.by("id").ascending()
                )
        );

        return PageResponse.from(
                shifts.map(mapper::toDto)
        );
    }

    @Transactional(readOnly = true)
    public PageResponse<ShiftResponse> findAllByAssignmentsIsEmpty(
            int page,
            int size
    ) {
        Page<Shift> shifts = repository.findAllByAssignmentsIsEmpty(
                PageRequest.of(
                        page,
                        size,
                        Sort.by("id").ascending()
                )
        );

        return PageResponse.from(
                shifts.map(mapper::toDto)
        );
    }

    // endregion

    // region PRIVATE HELPER METHODS

    private Shift getShift(UUID id) {
        Shift shift = repository.findById(id)
                .orElseThrow(() ->
                        new ShiftNotFoundException(id)
                );

        if (shift.isDeleted()) {
            throw new ShiftNotFoundException(id);
        }

        return shift;
    }

    // endregion
}