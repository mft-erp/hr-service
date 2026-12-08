package com.mftplus.hr.payrolls.repository;

import com.mftplus.hr.payrolls.enums.PayrollStatus;
import com.mftplus.hr.payrolls.model.PayrollPeriod;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface PayrollPeriodRepository extends JpaRepository<PayrollPeriod, UUID> {

    // جست‌وجوی دوره حقوقی با عنوان
    Optional<PayrollPeriod> findByTitle(String title);

    // جست‌وجوی دوره‌های حقوقی بر اساس بخشی از عنوان
    List<PayrollPeriod> findByTitleContaining(String title);

    // جست‌وجوی دوره های حقوقی از تاریخ
    List<PayrollPeriod> findByStartDateGreaterThanEqual(LocalDate startDate);

    // جست‌وجوی دوره های حقوقی تا تاریخ
    List<PayrollPeriod> findByEndDateLessThanEqual (LocalDate endDate);

    // جست‌وجوی دوره های حقوقی در بازه زمانی
    List<PayrollPeriod> findByEndDateGreaterThanEqualAndStartDateLessThanEqual(LocalDate startDate, LocalDate endDate);

    // جست‌وجوی دوره حقوقی بر اساس وضعیت دوره
    List<PayrollPeriod> findByStatus (PayrollStatus status);

    // بررسی وجود دوره حقوقی با عنوان مشخص
    boolean existsByTitle(String title);
}
