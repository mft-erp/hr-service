package com.mftplus.hr.personnels.model;

import com.mftplus.hr.core.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

/**
 * این کلاس برای ذخیره اطلاعات فایل‌های پیوست قراردادهای استخدامی است.
 * برای مثال، فایل اسکن‌شده قرارداد یا مدارک مربوط به قرارداد می‌توانند
 * به‌عنوان پیوست ثبت شوند.
 */
@Entity
@Table(name = "contract_attachments")
@Getter
@Setter
@NoArgsConstructor
@SuperBuilder
public class ContractAttachment extends BaseEntity {

    // نام فایل پیوست.
    @Column(name= "file_name",nullable = false, length = 255)
    private String fileName;

    // مسیر یا کلید ذخیره‌سازی فایل.
    @Column(name= "strong_key",nullable = false, length = 500)
    private String storageKey;

    // هر پیوست به یک قرارداد استخدامی مرتبط است؛ یک قرارداد می‌تواند چند پیوست داشته باشد.
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "employment_contract_id", nullable = false)
    private EmploymentContract employmentContract;
}