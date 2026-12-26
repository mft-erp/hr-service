package com.mftplus.hr.personnels.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.UUID;

/**
 * درخواست ایجاد یا ویرایش دپارتمان.
 */
@Schema(description = "درخواست اطلاعات دپارتمان")
public record DepartmentRequest(

        @NotBlank(message = "Department code is required")
        @Schema(example = "HR")
        String code,

        @NotBlank(message = "Department name is required")
        @Size(max = 100)
        @Schema(example = "Human Resources")
        String name,

        @Size(max = 500)
        @Schema(example = "Human resources department")
        String description,

        @Schema(example = "true")
        boolean active,

        @Schema(description = "شناسه دپارتمان والد")
        UUID parentId,

        @Schema(description = "شناسه کارمند مدیر دپارتمان")
        UUID managerId

) {
}