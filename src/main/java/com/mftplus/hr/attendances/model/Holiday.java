package com.mftplus.hr.attendances.model;


import com.mftplus.hr.core.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.time.LocalDate;

/**
 * این کلاس اطلاعات مربوط به روزهای تعطیل سازمان را نگهداری می‌کند.
 * شامل تاریخ و عنوان تعطیلی است و در مدیریت تقویم کاری و محاسبات حضور و غیاب استفاده می‌شود.
 * از کلاس BaseEntity برای دریافت ویژگی‌های مشترک موجودیت‌ها ارث‌بری می‌کند.
 */
@Entity
@Table(name = "holidays")

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@SuperBuilder
public class Holiday extends BaseEntity {

    // ====================== فیلدهای داخلی ======================

    // تاریخ روز تعطیل
    @Column(nullable = false)
    private LocalDate date;

    // عنوان روز تعطیل
    @Column(nullable = false, length = 100)
    private String title;
}
