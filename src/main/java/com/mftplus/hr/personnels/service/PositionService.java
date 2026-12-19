package com.mftplus.hr.personnels.service;

import com.mftplus.hr.personnels.model.Position;
import com.mftplus.hr.personnels.repository.PositionRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

/**
 * سرویس مدیریت عنوان‌های شغلی.
 * عملیات ثبت، ویرایش، حذف و دریافت عنوان‌های شغلی را انجام می‌دهد.
 */
@Service
@Transactional
public class PositionService {

    private final PositionRepository repository;

    public PositionService(PositionRepository repository) {
        this.repository = repository;
    }

    // ثبت یک عنوان شغلی
    public Position save(Position position) {
        if (repository.existsByTitle(position.getTitle())) {
            throw new IllegalArgumentException(
                    "Position title already exists: " + position.getTitle()
            );
        }
        return repository.save(position);
    }

    // ثبت چند عنوان شغلی
    public List<Position> saveAll(List<Position> positions) {
        return repository.saveAll(positions);
    }

    // ویرایش یک عنوان شغلی موجود
    public Position update(UUID id, Position position) {
        findById(id);
        position.setId(id);
        return repository.save(position);
    }

    // ویرایش چند عنوان شغلی موجود
    public List<Position> updateAll(List<Position> positions) {
        for (Position position : positions) {
            if (position.getId() == null) {
                throw new IllegalArgumentException(
                        "Position ID is required for update"
                );
            }
            findById(position.getId());
        }
        return repository.saveAll(positions);
    }

    // حذف یک عنوان شغلی
    public void deleteById(UUID id) {
        findById(id);
        repository.deleteById(id);
    }

    // حذف چند عنوان شغلی
    public void deleteAllById(List<UUID> ids) {
        for (UUID id : ids) {
            findById(id);
        }
        repository.deleteAllById(ids);
    }

    // دریافت همه عنوان‌های شغلی
    @Transactional(readOnly = true)
    public List<Position> findAll() {
        return repository.findAll();
    }

    // دریافت عنوان‌های شغلی به‌صورت صفحه‌بندی‌شده
    @Transactional(readOnly = true)
    public List<Position> findAll(int page, int size) {
        validatePage(page, size);
        return repository.findAll(PageRequest.of(page, size)).getContent();
    }

    // پیدا کردن عنوان شغلی با شناسه
    @Transactional(readOnly = true)
    public Position findById(UUID id) {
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
