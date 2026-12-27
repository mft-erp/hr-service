package com.mftplus.hr.payrolls.dto.request;

import com.mftplus.hr.payrolls.enums.SalaryItemCategory;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * درخواست ایجاد یا ویرایش نوع قلم حقوقی.
 *
 * @since 1.0.0
 */

public record SalaryItemTypeRequest(

        //todo: writing the message of NotBlank and NotNull And the example of Schema


        @NotBlank(message = "")
        @Size(min = 2 , max = 50 , message = "")
        @Schema(example = "")
        String code,

        @NotBlank(message = "")
        @Size(min = 2 , max = 60 , message = "")
        @Schema(example = "")
        String name,

        @Schema(example = "true")
        boolean active,

        @NotNull(message = "")
        @Schema(example = "EARNING")
        SalaryItemCategory category
) {
}
