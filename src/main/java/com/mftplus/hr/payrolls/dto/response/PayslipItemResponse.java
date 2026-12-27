package com.mftplus.hr.payrolls.dto.response;

import com.mftplus.hr.payrolls.enums.SalaryItemCategory;

import java.math.BigDecimal;
import java.util.UUID;

/**
 * پاسخ API برای ردیف قلم حقوقی (بدون Validation و بدون روابط).
 *
 * @since 1.0.0
 */

public record PayslipItemResponse(

        UUID id,

        String name,

        BigDecimal amount,

        String description,

        SalaryItemCategory category,

        UUID payslipId,

        UUID salaryItemTypeId,

        boolean deleted

) {
}
