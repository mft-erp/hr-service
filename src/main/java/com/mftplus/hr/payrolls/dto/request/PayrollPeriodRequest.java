package com.mftplus.hr.payrolls.dto.request;

import com.mftplus.hr.payrolls.enums.PayrollStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

/**
 * درخواست ایجاد یا ویرایش دوره حقوق و دستمزد.
 *
 * @since 1.0.0
 */

public record PayrollPeriodRequest(

        //todo: writing the message of NotBlank and NotNull And the example of Schema

        @NotBlank(message = "")
        @Size(min = 3, max = 50, message = "")
        @Schema(example = "December2026")
        String title,

        @NotNull(message = "")
        @Schema(example = "")
        LocalDate startDate,

        @NotNull(message = "")
        @Schema(example = "")
        LocalDate endDate,

        @NotNull(message = "")
        @Schema(example = "")
        PayrollStatus status

) {
}
