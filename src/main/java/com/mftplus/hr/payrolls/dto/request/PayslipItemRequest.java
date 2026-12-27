package com.mftplus.hr.payrolls.dto.request;

import com.mftplus.hr.payrolls.enums.SalaryItemCategory;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.util.UUID;

/**
 * درخواست ایجاد یا ویرایش ردیف قلم حقوقی.
 *
 * @since 1.0.0
 */

public record PayslipItemRequest(

        //todo: writing the message of NotBlank and NotNull And the example of Schema


        @NotBlank(message = "")
        @Size(max = 150, message = "")
        @Schema(example = "")
        String name,

        @NotNull(message = "")
        @DecimalMin(value = "0.00", message = "")
        @Schema(example = "")
        BigDecimal amount,

        @Size(max = 200, message = "")
        @Schema(example = "")
        String description,

        @NotNull(message = "")
        @Schema(example = "")
        SalaryItemCategory category,

        @NotNull(message = "")
        @Schema(example = "")
        UUID payslipId,

        @NotNull(message = "")
        @Schema(example = "")
        UUID salaryItemTypeId


) {
}
