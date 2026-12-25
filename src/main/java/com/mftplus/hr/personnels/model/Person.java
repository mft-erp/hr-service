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
    @Column(name= "first_name",nullable = false, length = 50)
    private String firstName;

    // نام خانوادگی شخص
    @Column(name= "last_name",nullable = false, length = 50)
    private String lastName;

    // کد ملی شخص
    @Column(name= "national_code",nullable = false, unique = true, length = 20)
    private String nationalCode;

    // تاریخ تولد شخص
    @Column(name= "birth_date")
    private LocalDate birthDate;

    // شماره تلفن همراه
    @Column(name= "mobile",length = 20)
    private String mobile;

    // آدرس ایمیل شخص
    @Column(name= "email",length = 100)
    private String email;

    // نشانی محل سکونت شخص
    @Column(name= "address",length = 500)
    private String address;

    // اطلاعات استخدامی مرتبط با این شخص
    @OneToOne(mappedBy = "person")
    private Employee employee;
}