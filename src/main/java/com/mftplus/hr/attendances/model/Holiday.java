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
 *
 * <p>شامل تاریخ و عنوان تعطیلی است و در مدیریت تقویم کاری و محاسبات
 * حضور و غیاب استفاده می‌شود.
 *
 * <p>ویژگی‌های مشترک موجودیت‌ها را از {@link BaseEntity} به ارث می‌برد.
 *
 * @author siyavash-afeilyzadeh
 * @since 1.0.0
 */
@Entity
@Table(name = "holidays")

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@SuperBuilder
public class Holiday extends BaseEntity {

    /**
     * تاریخ روز تعطیلی که مربوط به این رکورد است
     */
    @Column(name = "date", nullable = false)
    private LocalDate date;

    /**
     * عنوان روز تعطیلی که مربوط به این رکورد است، حداکثر 100 کاراکتر
     */
    @Column(name = "title", nullable = false, length = 100)
    private String title;
}
