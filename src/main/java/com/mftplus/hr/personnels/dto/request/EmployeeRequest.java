package com.mftplus.hr.personnels.dto.request;

import com.mftplus.hr.personnels.enums.EmployeeStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;
import java.util.UUID;

/**
 * درخواست ایجاد یا ویرایش اطلاعات استخدامی کارمند.
 */
@Schema(description = "درخواست اطلاعات کارمند")
public record EmployeeRequest(

        @NotBlank(message = "Personnel code is required")
        @Size(max = 255)
        @Schema(example = "EMP-1001")
        String personnelCode,

        @NotNull(message = "Hire date is required")
        @PastOrPresent(message = "Hire date cannot be in the future")
        @Schema(example = "2025-03-01")
        LocalDate hireDate,

        @NotNull(message = "Employee status is required")
        @Schema(example = "ACTIVE")
        EmployeeStatus status,

        @NotNull(message = "Person ID is required")
        UUID personId,

        @NotNull(message = "Department ID is required")
        UUID departmentId,

        @NotNull(message = "Position ID is required")
        UUID positionId

) {
}