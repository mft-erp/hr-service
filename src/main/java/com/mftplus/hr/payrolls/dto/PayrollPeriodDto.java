package com.mftplus.hr.payrolls.dto;

import com.mftplus.hr.payrolls.enums.PayrollStatus;
import com.mftplus.hr.payrolls.model.Payslip;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;
import java.util.List;

public record PayrollPeriodDto(

        @Schema(example = "December2026")
        @Size(max = 30)
        String title,

        @NotNull(message = "start date is required")
        @Schema(example = "2025-08-01")
        LocalDate startDate,

        @NotNull(message = "endDate is required")
        @Schema(example = "2025-08-30")
        LocalDate endDate,

        PayrollStatus status,

        List<Payslip> payslips

){}

