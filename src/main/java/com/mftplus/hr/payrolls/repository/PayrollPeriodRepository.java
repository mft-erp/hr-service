package com.mftplus.hr.payrolls.repository;

import com.mftplus.hr.payrolls.dto.response.PayrollPeriodResponse;
import com.mftplus.hr.payrolls.enums.PayrollStatus;
import com.mftplus.hr.payrolls.model.PayrollPeriod;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface PayrollPeriodRepository extends JpaRepository<PayrollPeriod, UUID> {

    // جست‌وجوی دوره حقوقی براساس عنوان
    Optional<PayrollPeriod> findByTitle(String title);

    // جست‌وجوی دوره‌های حقوقی بر اساس بخشی از عنوان
    List<PayrollPeriod> findByTitleContaining(String title);

    //(دوره های شروع شده از تاریخ مشخص ) جست‌وجوی دوره های حقوقی از تاریخ
    List<PayrollPeriod> findByStartDateGreaterThanEqual(LocalDate startDate);

    // (دوره های پایان یافته تا تاریخ مشخص) جست‌وجوی دوره های حقوقی تا تاریخ
    List<PayrollPeriod> findByEndDateLessThanEqual (LocalDate endDate);

    // جست‌وجوی دوره های حقوقی در بازه زمانی
    List<PayrollPeriod> findByEndDateGreaterThanEqualAndStartDateLessThanEqual(LocalDate startDate, LocalDate endDate);

    // جست‌وجوی دوره حقوقی بر اساس وضعیت دوره
    List<PayrollPeriod> findByStatus (PayrollStatus status);

    //دریافت لیست تمام دوره های حقوقی براساس زمان و به ترتیب
    List<PayrollPeriod> findByStatusOrderByStartDateDesc (PayrollStatus status);

    //دریافت لیست تمام دوره های حقوقی براساس زمان و به ترتیب بدون ورودی وضعیت
    List<PayrollPeriodResponse> findAllByOrderByStartDateDesc();

    List<PayrollPeriodResponse> findAllByOrderByStartDateDesc(int page, int size);

    // بررسی وجود دوره حقوقی با عنوان مشخص
    boolean existsByTitle(String title);


}
