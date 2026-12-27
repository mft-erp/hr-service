package com.mftplus.hr.payrolls.dto.response;

import com.mftplus.hr.payrolls.enums.PayrollStatus;

import java.time.LocalDate;
import java.util.UUID;

/**
 * پاسخ API برای دوره حقوق و دستمزد (بدون Validation و بدون لیست/روابط).
 *
 * @since 1.0.0
 */

public record PayrollPeriodResponse(

        UUID id,

        String title,

        LocalDate startDate,

        LocalDate endDate,

        PayrollStatus status,

        boolean deleted
) {
}
