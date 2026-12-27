package com.mftplus.hr.payrolls.dto.response;

import com.mftplus.hr.payrolls.enums.SalaryItemCategory;

import java.util.UUID;

/**
 * پاسخ API برای نوع قلم حقوقی (بدون Validation).
 *
 * @since 1.0.0
 */

public record SalaryItemTypeResponse(

        UUID id,

        String code,

        String name,

        boolean active,

        SalaryItemCategory category,

        boolean deleted
) {
}
