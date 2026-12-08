package com.mftplus.hr.payrolls.repository;

import com.mftplus.hr.payrolls.enums.SalaryItemCategory;
import com.mftplus.hr.payrolls.model.PayslipItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public interface PayslipItemRepository extends JpaRepository<PayslipItem, UUID> {

    // جست‌وجوی تمام اقلام یک فیش حقوقی
    List<PayslipItem> findByPayslip_Id(UUID payslipId);

    // جست‌وجوی اقلام بر اساس دسته‌بندی
    List<PayslipItem> findByCategory(SalaryItemCategory category);

    // جست‌وجوی اقلام بر اساس نام
    List<PayslipItem> findByNameContainingIgnoreCase(String name);

    // جست‌وجوی اقلام بر اساس فیش حقوقی و دسته‌بندی
    List<PayslipItem> findByPayslip_IdAndCategory(
            UUID payslipId,
            SalaryItemCategory category
    );

    // جست‌وجوی اقلام با مبلغ بیشتر یا مساوی مقدار مشخص
    List<PayslipItem> findByAmountGreaterThanEqual(BigDecimal amount);

    // جست‌وجوی اقلام در محدوده مبلغی
    List<PayslipItem> findByAmountBetween(
            BigDecimal minAmount,
            BigDecimal maxAmount
    );

    // شمارش اقلام یک فیش حقوقی
    long countByPayslip_Id(UUID payslipId);
}
