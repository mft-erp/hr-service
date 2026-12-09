package com.mftplus.hr.personnels.model;

import com.mftplus.hr.core.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.LocalDate;

/**
 * این کلاس برای نگهداری اطلاعات هویتی و تماس اشخاص است.
 * اطلاعاتی مانند نام، نام خانوادگی، کد ملی، تاریخ تولد،
 * شماره همراه، ایمیل و نشانی در این کلاس ذخیره می‌شوند.
 *
 * اطلاعات شخص از اطلاعات استخدامی جدا نگه داشته شده است؛
 * بنابراین کلاس Employee می‌تواند از این کلاس برای مشخص کردن
 * هویت فرد استخدام‌شده استفاده کند.
 */
@Entity
@Table(name = "persons")

@Getter
@Setter
@NoArgsConstructor
@SuperBuilder
public class Person extends BaseEntity {

    // نام شخص
    @Column(nullable = false, length = 50)
    private String firstName;

    // نام خانوادگی شخص
    @Column(nullable = false, length = 50)
    private String lastName;

    // کد ملی شخص
    @Column(nullable = false, unique = true, length = 20)
    private String nationalCode;

    // تاریخ تولد شخص
    private LocalDate birthDate;

    // شماره تلفن همراه
    @Column(length = 20)
    private String mobile;

    // آدرس ایمیل شخص
    @Column(length = 100)
    private String email;

    // نشانی محل سکونت شخص
    @Column(length = 500)
    private String address;
}