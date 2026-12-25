package com.mftplus.hr.personnels.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * درخواست ایجاد یا ویرایش سمت شغلی.
 */
@Schema(description = "درخواست اطلاعات سمت شغلی")
public record PositionRequest(

        @NotBlank(message = "Position title is required")
        @Size(max = 100)
        @Schema(example = "Java Developer")
        String title,

        @Size(max = 500)
        @Schema(example = "Develops enterprise Java applications")
        String description,

        @Schema(example = "true")
        boolean active

) {
}