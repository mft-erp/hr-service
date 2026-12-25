package com.mftplus.hr.personnels.model;

import com.mftplus.hr.core.entity.BaseEntity;
import com.mftplus.hr.personnels.enums.EmployeeStatus;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * این کلاس برای ثبت اطلاعات استخدامی کارکنان سازمان است.
 * اطلاعات هویتی شخص در کلاس Person نگهداری می‌شود و این کلاس
 * اطلاعات مرتبط با استخدام، مانند کد پرسنلی، تاریخ استخدام،
 * وضعیت همکاری، دپارتمان و سمت شغلی را نگهداری می‌کند.
 */
@Entity
@Table(name = "employees")

@Getter
@Setter
@NoArgsConstructor
@SuperBuilder
public class Employee extends BaseEntity {

    // کد پرسنلی کارمند
    @Column(name= "personnel_code",nullable = false, unique = true, length = 50)
    private String personnelCode;

    // تاریخ استخدام کارمند
    @Column(name= "hire_date",nullable = false)
    private LocalDate hireDate;

    // وضعیت همکاری کارمند؛ مقدار اولیه ACTIVE است.
    @Builder.Default
    @Enumerated(EnumType.STRING)
    @Column(name= "employee_status",nullable = false)
    private EmployeeStatus status = EmployeeStatus.ACTIVE;

    // ارتباط یک‌به‌یک با اطلاعات شخص در کلاس Person
    // هر کارمند باید به یک شخص متصل باشد و هر شخص حداکثر به یک کارمند متصل می‌شود.
    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "person_id", nullable = false, unique = true)
    private Person person;

    // دپارتمان محل فعالیت کارمند
    // چند کارمند می‌توانند در یک دپارتمان فعالیت کنند.
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "department_id", nullable = false)
    private Department department;

    // سمت شغلی کارمند، مانند برنامه‌نویس یا کارشناس منابع انسانی
    // چند کارمند می‌توانند سمت شغلی یکسانی داشته باشند.
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "position_id", nullable = false)
    private Position position;

    // دپارتمان‌هایی که این کارمند مدیریت می‌کند
    @Builder.Default
    @OneToMany(mappedBy = "manager")
    private List<Department> managedDepartments = new ArrayList<>();

    // قراردادهای استخدامی این کارمند
    @Builder.Default
    @OneToMany(mappedBy = "employee")
    private List<EmploymentContract> contracts = new ArrayList<>();
}