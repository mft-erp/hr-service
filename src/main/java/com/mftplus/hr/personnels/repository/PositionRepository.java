package com.mftplus.hr.personnels.repository;

import com.mftplus.hr.personnels.model.Position;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface PositionRepository
        extends JpaRepository<Position, UUID> {
    //پیدا کردن عنوان شغلی
    Optional<Position> findByTitle(String title);
    //بررسی تکراری بودن عنوان شغلی
    boolean existsByTitle(String title);
}
