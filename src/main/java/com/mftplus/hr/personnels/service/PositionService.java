
package com.mftplus.hr.personnels.service;

import com.mftplus.hr.personnels.dto.request.PositionRequest;
import com.mftplus.hr.personnels.dto.response.PositionResponse;
import com.mftplus.hr.personnels.mapper.PositionMapper;
import com.mftplus.hr.personnels.model.Position;
import com.mftplus.hr.personnels.repository.PositionRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * سرویس مدیریت عنوان‌های شغلی.
 * عملیات ثبت، ویرایش، حذف و دریافت عنوان‌های شغلی را انجام می‌دهد.
 */
@Service
@Transactional
public class PositionService {

    private final PositionRepository repository;
    private final PositionMapper mapper;

    public PositionService(
            PositionRepository repository,
            PositionMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    // ثبت یک عنوان شغلی
    public PositionResponse save(PositionRequest request) {
        if (repository.existsByTitle(request.title())) {
            throw new IllegalArgumentException(
                    "Position title already exists: " + request.title()
            );
        }

        Position position = mapper.toEntity(request);
        Position savedPosition = repository.save(position);

        return mapper.toDto(savedPosition);
    }

    // ثبت چند عنوان شغلی
    public List<PositionResponse> saveAll(List<PositionRequest> requests) {
        List<Position> positions = mapper.toEntityList(requests);

        List<Position> savedPositions = repository.saveAll(positions);

        return mapper.toResponseList(savedPositions);
    }

    // ویرایش یک عنوان شغلی موجود
    public PositionResponse update(UUID id, PositionRequest request) {
        Position existingPosition = findEntityById(id);

        if (!existingPosition.getTitle().equals(request.title())
                && repository.existsByTitle(request.title())) {
            throw new IllegalArgumentException(
                    "Position title already exists: " + request.title()
            );
        }

        existingPosition.setTitle(request.title());
        existingPosition.setDescription(request.description());
        existingPosition.setActive(request.active());

        Position updatedPosition = repository.save(existingPosition);

        return mapper.toDto(updatedPosition);
    }

    // ویرایش چند عنوان شغلی موجود
    public List<PositionResponse> updateAll(
            Map<UUID, PositionRequest> requests) {

        List<Position> positions = new ArrayList<>();

        for (Map.Entry<UUID, PositionRequest> entry : requests.entrySet()) {
            UUID id = entry.getKey();
            PositionRequest request = entry.getValue();

            Position existingPosition = findEntityById(id);

            if (!existingPosition.getTitle().equals(request.title())
                    && repository.existsByTitle(request.title())) {
                throw new IllegalArgumentException(
                        "Position title already exists: " + request.title()
                );
            }

            existingPosition.setTitle(request.title());
            existingPosition.setDescription(request.description());
            existingPosition.setActive(request.active());

            positions.add(existingPosition);
        }

        List<Position> updatedPositions = repository.saveAll(positions);

        return mapper.toResponseList(updatedPositions);
    }

    // حذف یک عنوان شغلی
    public void deleteById(UUID id) {
        findEntityById(id);
        repository.deleteById(id);
    }

    // حذف چند عنوان شغلی
    public void deleteAllById(List<UUID> ids) {
        for (UUID id : ids) {
            findEntityById(id);
        }

        repository.deleteAllById(ids);
    }

    // دریافت همه عنوان‌های شغلی
    @Transactional(readOnly = true)
    public List<PositionResponse> findAll() {
        return mapper.toResponseList(repository.findAll());
    }

    // دریافت عنوان‌های شغلی به‌صورت صفحه‌بندی‌شده
    @Transactional(readOnly = true)
    public List<PositionResponse> findAll(int page, int size) {
        validatePage(page, size);

        List<Position> positions = repository.findAll(
                PageRequest.of(page, size)
        ).getContent();

        return mapper.toResponseList(positions);
    }

    // دریافت یک عنوان شغلی به‌صورت Response DTO
    @Transactional(readOnly = true)
    public PositionResponse findById(UUID id) {
        return mapper.toDto(findEntityById(id));
    }

    // پیدا کردن Entity عنوان شغلی با شناسه
    private Position findEntityById(UUID id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Position not found: " + id
                ));
    }

    // بررسی معتبر بودن شماره صفحه و اندازه صفحه
    private void validatePage(int page, int size) {
        if (page < 0 || size <= 0) {
            throw new IllegalArgumentException(
                    "Page must be >= 0 and size must be > 0"
            );
        }
    }
}
