package com.mftplus.hr.payrolls.model;

import com.mftplus.hr.core.entity.BaseEntity;
import com.mftplus.hr.payrolls.enums.PayslipStatus;
import com.mftplus.hr.payrolls.enums.SalaryItemCategory;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "salary_item_types")

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@SuperBuilder
public class SalaryItemType extends BaseEntity {

    // ====================== فیلدهای داخلی ======================

    // کد نوع قلم حقوقی
    @Column(nullable = false, length = 30)
    private String code;

    // نام نوع قلم حقوقی
    @Column(nullable = false, length = 50)
    private String name;

    // وضعیت نوع قلم حقوقی
    @Builder.Default
    @Column(nullable = false)
    private boolean isActive = true;

    // ====================== فیلدهای ارجاعی ======================

    // دسته قلم حقوقی
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private PayslipStatus status;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private SalaryItemCategory category;
}
