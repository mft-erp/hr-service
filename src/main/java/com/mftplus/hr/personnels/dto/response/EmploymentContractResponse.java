package com.mftplus.hr.personnels.dto.response;

import com.mftplus.hr.personnels.enums.ContractStatus;
import com.mftplus.hr.personnels.enums.ContractType;
import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

/**
 * پاسخ اطلاعات قرارداد استخدامی.
 */
@Schema(description = "پاسخ اطلاعات قرارداد استخدامی")
public record EmploymentContractResponse(
        UUID id,
        boolean isDeleted,
        String contractNumber,
        LocalDate startDate,
        LocalDate endDate,
        ContractType type,
        ContractStatus status,
        BigDecimal baseSalary,
        BigDecimal weeklyWorkingHours,
        String description,
        UUID employeeId,
        Instant createdAt,
        String createdBy,
        Instant lastModifiedAt,
        String lastModifiedBy,
        Long version
) {
}