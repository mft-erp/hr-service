package com.mftplus.hr.core.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;

import java.io.Serializable;
import java.time.Instant;
import java.util.UUID;

/**
 * کلاس پایهٔ موجودیت‌ها که ویژگی‌های مشترک آن‌ها را نگه‌داری می‌کند.
 *
 * <p>شناسهٔ یکتا، اطلاعات ممیزی (Audit)، وضعیت حذف نرم و نسخهٔ رکورد
 * برای کنترل هم‌زمانی خوش‌بینانه را در اختیار موجودیت‌های فرزند قرار می‌دهد.</p>
 *
 * @since 1.0.0
 */
@MappedSuperclass
@NoArgsConstructor
@Getter
@Setter
@ToString
@SuperBuilder
public abstract class BaseEntity implements Serializable {

    /**
     * شناسهٔ یکتای موجودیت که هنگام ایجاد رکورد به‌صورت خودکار تولید می‌شود.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    /**
     * زمان ایجاد رکورد.
     */
    @CreatedDate
    @Column(name = "created_at", updatable = false)
    private Instant createdAt;

    /**
     * شناسه یا نام ایجادکنندهٔ رکورد.
     */
    @CreatedBy
    @Column(name = "created_by", updatable = false)
    private String createdBy;

    /**
     * زمان آخرین به‌روزرسانی رکورد.
     */
    @LastModifiedDate
    @Column(name = "last_modified_at")
    private Instant lastModifiedAt;

    /**
     * شناسه یا نام آخرین به‌روزرسانی‌کنندهٔ رکورد.
     */
    @LastModifiedBy
    @Column(name = "last_modified_by")
    private String lastModifiedBy;

    /**
     * زمان حذف نرم رکورد؛ در صورت حذف نشدن، مقدار آن {@code null} است.
     */
    @Column(name = "deleted_at")
    private Instant deletedAt;

    /**
     * وضعیت حذف نرم رکورد؛ مقدار {@code true} نشان‌دهندهٔ حذف شدن رکورد است.
     */
    @Builder.Default
    @Column(name = "deleted", nullable = false)
    private boolean isDeleted = false;

    /**
     * نسخهٔ رکورد برای کنترل هم‌زمانی خوش‌بینانه (Optimistic Locking).
     */
    @Version
    private Long version;
}
