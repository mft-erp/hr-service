package com.mftplus.hr.payrolls.dto.response;

import com.mftplus.hr.payrolls.enums.PayslipStatus;

import java.math.BigDecimal;
import java.util.UUID;

/**
 * پاسخ API برای فیش حقوقی (بدون Validation و بدون لیست/روابط).
 *
 * @since 1.0.0
 */

public record PayslipResponse(

        UUID id,

        BigDecimal baseSalary,

        BigDecimal workedHours,

        BigDecimal overtimeHours,

        BigDecimal underTimeHours,

        BigDecimal grossSalary,

        BigDecimal netSalary,

        PayslipStatus status,

        UUID employeeId,

        UUID employmentContract,

        UUID payrollPeriodId,

        boolean deleted

) {
}
