package com.mftplus.hr.payrolls.repository;

import com.mftplus.hr.payrolls.enums.SalaryItemCategory;
import com.mftplus.hr.payrolls.model.SalaryItemType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface SalaryItemTypeRepository extends JpaRepository<SalaryItemType, UUID> {

    // جست‌وجوی نوع قلم حقوقی با کد
    Optional<SalaryItemType> findByCode(String code);

    // بررسی وجود نوع قلم حقوقی با کد مشخص (بررسی تکراری بودن کد)
    boolean existsByCode(String code);

    boolean existsByCodeAndIdNot(String code, UUID id);

    // جست‌وجوی نوع قلم حقوقی بر اساس نام
    List<SalaryItemType> findByNameContainingIgnoreCase(String name);

    // جست‌وجوی نوع قلم حقوقی بر اساس دسته‌بندی
    List<SalaryItemType> findByCategory(SalaryItemCategory category);

    // جست‌وجوی انواع اقلام حقوقی فعال
    List<SalaryItemType> findByIsActiveTrue();

    // جست‌وجوی انواع اقلام حقوقی بر اساس چند دسته‌بندی
    List<SalaryItemType> findByCategoryIn(Collection<SalaryItemCategory> categories);

    // جست‌وجوی انواع اقلام حقوقی غیرفعال
    List<SalaryItemType> findByIsActiveFalse();

    // جست‌وجوی نوع قلم حقوقی با تطبیق دقیق نام
    Optional<SalaryItemType> findByName(String name);
}
