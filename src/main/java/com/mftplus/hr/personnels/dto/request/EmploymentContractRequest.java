package com.mftplus.hr.personnels.dto.request;

import com.mftplus.hr.personnels.enums.ContractStatus;
import com.mftplus.hr.personnels.enums.ContractType;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

/**
 * درخواست ایجاد یا ویرایش قرارداد استخدامی.
 */
@Schema(description = "درخواست اطلاعات قرارداد استخدامی")
public record EmploymentContractRequest(

        @NotBlank(message = "Contract number is required")
        @Schema(example = "CON-1001")
        String contractNumber,

        @NotNull(message = "Start date is required")
        @Schema(example = "2026-01-01")
        LocalDate startDate,

        @Schema(example = "2026-12-31")
        LocalDate endDate,

        @NotNull(message = "Contract type is required")
        @Schema(example = "PERMANENT")
        ContractType type,

        @NotNull(message = "Contract status is required")
        @Schema(example = "DRAFT")
        ContractStatus status,

        @NotNull(message = "Base salary is required")
        @DecimalMin(value = "0.0", message = "Base salary cannot be negative")
        @Schema(example = "45000000.00")
        BigDecimal baseSalary,

        @NotNull(message = "Weekly working hours are required")
        @Positive(message = "Weekly working hours must be positive")
        @Schema(example = "40.00")
        BigDecimal weeklyWorkingHours,

        @Size(max = 500)
        @Schema(example = "Employment contract")
        String description,

        @NotNull(message = "Employee ID is required")
        UUID employeeId

) {
}