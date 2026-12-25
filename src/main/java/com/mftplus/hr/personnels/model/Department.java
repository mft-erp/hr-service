package com.mftplus.hr.personnels.model;

import com.mftplus.hr.core.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.List;

/**
 * این کلاس برای نگهداری اطلاعات دپارتمان‌ها یا واحدهای سازمانی است.
 * برای مثال، واحد منابع انسانی، مالی یا فناوری اطلاعات.
 *
 * هر دپارتمان می‌تواند یک دپارتمان والد و چند دپارتمان زیرمجموعه داشته باشد.
 * همچنین می‌توان برای هر دپارتمان یک مدیر مشخص کرد.
 */
@Entity
@Table(name = "departments")

@NoArgsConstructor
@Getter
@Setter
@SuperBuilder
public class Department extends BaseEntity {

    // کد اختصاصی دپارتمان
    @Column(name= "code",nullable = false, unique = true, length = 50)
    private String code;

    // نام دپارتمان
    @Column(name= "name",nullable = false, length = 100)
    private String name;

    // توضیحات تکمیلی دپارتمان
    @Column(name= "description",length = 500)
    private String description;

    // مقدار پیش‌فرض فیلد active برابر true است؛ یعنی دپارتمان فعال است.
    @Builder.Default
    @Column(name= "is_active",nullable = false)
    private boolean active = true;

    // ارتباط با دپارتمان والد؛ برای ساخت ساختار درختی دپارتمان‌ها
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_id")
    private Department parent;

    // فهرست دپارتمان‌های زیرمجموعه این دپارتمان
    @Builder.Default
    @OneToMany(mappedBy = "parent")
    private List<Department> children = new ArrayList<>();

    // مدیر این دپارتمان؛ به یک موجودیت Employee اشاره می‌کند.
    // چند دپارتمان می‌توانند به یک مدیر مرتبط باشند.
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "manager_id")
    private Employee manager;

    // کارمندان این دپارتمان
    @Builder.Default
    @OneToMany(mappedBy = "department")
    private List<Employee> employees = new ArrayList<>();
}