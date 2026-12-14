package com.mftplus.hr.core.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.io.Serializable;
import java.time.Instant;
import java.util.UUID;

/**
 * کلاس پایهٔ موجودیت‌ها که ویژگی‌های مشترک آن‌ها را نگه‌داری می‌کند.
 *
 * <p>شناسه، زمان‌های ایجاد و به‌روزرسانی، وضعیت حذف نرم و نسخهٔ رکورد
 * برای کنترل هم‌زمانی را در اختیار موجودیت‌های فرزند قرار می‌دهد.
 *
 * @since 1.0.0
 */
@MappedSuperclass

@NoArgsConstructor
@Getter
@Setter
@ToString
@SuperBuilder
public class BaseEntity implements Serializable {
    /**
     * شناسهٔ یکتای موجودیت که هنگام ایجاد تولید می‌شود.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    protected UUID id;

    /**
     * زمان ایجاد رکورد.
     */
    @JsonIgnore
    private Instant createdAt;

    /**
     * زمان آخرین به‌روزرسانی رکورد.
     */
    @JsonIgnore
    private Instant updatedAt;

    /**
     * زمان حذف نرم رکورد؛ در صورت حذف نشدن مقدار آن {@code null} است.
     */
    @JsonIgnore
    private Instant deletedAt;

    /**
     * مشخص می‌کند رکورد فعال است یا خیر.
     */
    @Builder.Default
    @Column(nullable = false)
    private boolean isActive = true;

    /**
     * مشخص می‌کند رکورد به‌صورت نرم حذف شده است یا خیر.
     */
    @Builder.Default
    @Column(name = "deleted")
    private boolean isDeleted = false;

    /**
     * نسخهٔ رکورد برای کنترل هم‌زمانی خوش‌بینانه.
     */
    @Version
    @JsonIgnore
    private Long version;
}
