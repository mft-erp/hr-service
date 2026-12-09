package com.mftplus.hr.personnels.repository;

import com.mftplus.hr.personnels.model.Department;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface DepartmentRepository
        extends JpaRepository<Department, UUID> {
    //دپارتمان را با کد پیدا می‌کند
    Optional<Department> findByCode(String code);
    //بررسی می‌کند کد دپارتمان قبلاً ثبت شده یا نه
    boolean existsByCode(String code);
}