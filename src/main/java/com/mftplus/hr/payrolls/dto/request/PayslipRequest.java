package com.mftplus.hr.payrolls.dto.request;

import com.mftplus.hr.payrolls.enums.PayslipStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.util.UUID;

/**
 * درخواست ایجاد یا ویرایش فیش حقوقی.
 *
 * @since 1.0.0
 */

public record PayslipRequest(

        //todo: writing the message of NotBlank and NotNull And the example of Schema


        @NotNull(message = "")
        @DecimalMin(value = "0.00", message = "")
        @Schema(example = "")
        BigDecimal baseSalary,

        @NotNull(message = "")
        @DecimalMin(value = "0.00", message = "")
        @Schema(example = "")
        BigDecimal workedHours,

        @NotNull(message = "")
        @DecimalMin(value = "0.00", message = "")
        @Schema(example = "")
        BigDecimal overTimeHours,

        @NotNull(message = "")
        @DecimalMin(value = "0.00", message = "")
        @Schema(example = "")
        BigDecimal underTimeHours,

        @NotNull(message = "")
        @Schema(example = "")
        PayslipStatus status,

        @NotNull(message = "")
        @Schema(example = "")
        UUID employeeId,

        @NotNull(message = "")
        @Schema(example = "")
        UUID employeeContractId,

        @NotNull(message = "")
        @Schema(example = "")
        UUID payrollPeriodId


) {
}
