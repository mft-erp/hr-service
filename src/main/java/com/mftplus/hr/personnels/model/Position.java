package com.mftplus.hr.personnels.model;

import com.mftplus.hr.core.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;
import java.util.ArrayList;
import java.util.List;

/**
 * این کلاس برای نگهداری سمت‌ها و عنوان‌های شغلی سازمان است.
 * برای مثال، برنامه‌نویس، مدیر منابع انسانی یا کارشناس مالی.
 * اطلاعاتی مانند عنوان سمت، توضیحات و فعال یا غیرفعال بودن آن
 * در این کلاس ذخیره می‌شوند.
 */
@Entity
@Table(name = "positions")

@Getter
@Setter
@NoArgsConstructor
@SuperBuilder
public class Position extends BaseEntity {

    // عنوان سمت شغلی
    @Column(name= "title",nullable = false, unique = true, length = 100)
    private String title;

    // توضیحات مربوط به سمت شغلی
    @Column(name= "description",length = 500)
    private String description;

    // وضعیت فعال بودن سمت شغلی؛ مقدار پیش‌فرض true است.
    @Builder.Default
    @Column(name= "is_active",nullable = false)
    private boolean active = true;

    // کارمندانی که این سمت شغلی را دارند
    @Builder.Default
    @OneToMany(mappedBy = "position")
    private List<Employee> employees = new ArrayList<>();
}