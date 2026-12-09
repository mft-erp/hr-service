package com.mftplus.hr.personnels.repository;

import com.mftplus.hr.personnels.model.Person;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface PersonRepository
        extends JpaRepository<Person, UUID> {
    //امکان جست‌وجو با کد ملی
    Optional<Person> findByNationalCode(String nationalCode);
    //بررسی تکراری بودن کد ملی
    boolean existsByNationalCode(String nationalCode);
}