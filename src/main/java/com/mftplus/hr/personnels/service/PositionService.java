package com.mftplus.hr.personnels.service;

import com.mftplus.hr.personnels.model.Position;
import com.mftplus.hr.personnels.repository.PositionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

/**
 * این کلاس منطق مربوط به مدیریت سمت‌های شغلی سازمان را انجام می‌دهد.
 * امکان دریافت سمت‌ها، جست‌وجو بر اساس شناسه و عنوان شغلی
 * و ذخیره سمت را فراهم می‌کند.
 */
@Service
@Transactional
public class PositionService {

    private final PositionRepository positionRepository;
    public PositionService(PositionRepository positionRepository) {
        this.positionRepository = positionRepository;
    }

    /**
     * تمام سمت‌های شغلی ثبت‌شده را دریافت می‌کند.
     */
    @Transactional(readOnly = true)
    public List<Position> findAll() {
        return positionRepository.findAll();
    }

    /**
     * سمت شغلی را با شناسه پیدا می‌کند.
     */
    @Transactional(readOnly = true)
    public Position findById(UUID id) {
        return positionRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Position not found: " + id
                        ));
    }

    /**
     * سمت شغلی را با عنوان پیدا می‌کند.
     */
    @Transactional(readOnly = true)
    public Position findByTitle(String title) {
        return positionRepository.findByTitle(title)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Position not found: " + title
                        ));
    }

    /**
     * سمت شغلی را ذخیره می‌کند؛ ابتدا تکراری نبودن عنوان بررسی می‌شود.
     */
    public Position save(Position position) {

        // بررسی می‌کند آیا عنوان شغلی قبلاً ثبت شده است.
        if (positionRepository.existsByTitle(position.getTitle())) {

            // اگر عنوان تکراری باشد، ذخیره انجام نمی‌شود.
            throw new IllegalArgumentException(
                    "Position title already exists: "
                            + position.getTitle()
            );
        }

        // اگر عنوان تکراری نباشد، سمت شغلی ذخیره می‌شود.
        return positionRepository.save(position);
    }
}