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
import java.time.LocalTime;
import java.util.List;

/**
 * این کلاس الگوهای زمانی شیفت کاری سازمان را تعریف و نگهداری می‌کند.
 *
 * <p> شامل نام شیفت، ساعت شروع و پایان، مدت زمان استراحت، مهلت مجاز
 * تأخیر و وضعیت فعالیت آن است.
 * <p>
 * شناسه به یک کارمند اشاره دارد و دقیقاً به یک {@link ShiftAssignment} وابسته است.
 *
 * <p>ویژگی‌های مشترک موجودیت‌ها را از {@link BaseEntity} به ارث می‌برد.
 *
 * @author siyavash-afeilyzadeh
 * @see ShiftAssignment
 * @since 1.0.0
 */

@Entity
@Table(name = "shifts")

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@SuperBuilder
public class Shift extends BaseEntity {

    /**
     * عنوان شیفت درج میگردد، حداکثر 50 کاراکتر
     */
    @Column(name = "name", nullable = false, length = 50)
    private String name;

    /**
     * زمان آغاز شیفت درج میگردد
     */
    @Column(name = "start_time")
    private LocalTime startTime;

    /**
     * زمان پایان شیفت درج میگردد
     */
    @Column(name = "end_time")
    private LocalTime endTime;

    /**
     * مدت زمان استراحت مجاز در شیفت (به دقیقه)
     */
    @Column(name = "break_minutes")
    private Integer breakMinutes;

    /**
     * مدت زمان تأخیر در شیفت (به دقیقه)
     */
    @Column(name = "grace_minutes")
    private Integer graceMinutes;

    /**
     * وضعیت فعال بودن این شیفت
     */
    @Column(name = "is_active")
    private Boolean active;

    /**
     * <p>این شیغت میتواند به لیستی از کارمندان تخصیص یابد
     * <p> نحوه مدیریت آن به کلاس {@link ShiftAssignment} سپرده شده.
     * <p>مالک رابطه {@link ShiftAssignment} است.
     */
    @OneToMany(mappedBy = "shift")
    private List<ShiftAssignment> assignments;
}
