package com.mftplus.hr.attendances.model;

import com.mftplus.hr.core.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.time.LocalDate;
import java.util.List;

/**
 * این کلاس الگوهای زمانی شیفت کاری سازمان را تعریف و نگهداری می‌کند.
 * شامل نام شیفت، ساعت شروع و پایان، مدت زمان استراحت، مهلت مجاز تأخیر و وضعیت فعالیت آن است.
 * از کلاس BaseEntity برای دریافت ویژگی‌های مشترک موجودیت‌ها ارث‌بری می‌کند.
 */
@Entity
@Table(name = "shifts")

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@SuperBuilder
public class Shift extends BaseEntity {

    // ====================== فیلدهای داخلی ======================

    // عنوان شیفت
    @Column(nullable = false, length = 50)
    private String name;

    // زمان آغاز شیفت کاری
    private LocalDate startTime;

    // زمان پایان شیفت کاری
    private LocalDate endTime;

    // 	مدت زمان استراحت (دقیقه)
    private Integer breakMinutes;

    // مهلت مجاز تأخیر (دقیقه)
    private Integer graceMinutes;

    // 	وضعیت فعال بودن شیفت
    private Boolean isActive;

    // ====================== فیلدهای ارجاعی ======================

    // 	تخصیص شیفت
    @OneToMany(mappedBy = "shift")
    private List<ShiftAssignment> assignments;
}
