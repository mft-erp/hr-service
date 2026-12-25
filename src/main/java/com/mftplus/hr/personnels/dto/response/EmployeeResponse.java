package com.mftplus.hr.personnels.dto.response;

import com.mftplus.hr.personnels.enums.EmployeeStatus;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

/**
 * پاسخ اطلاعات استخدامی کارمند.
 */
@Schema(description = "پاسخ اطلاعات کارمند")
public record EmployeeResponse(
        UUID id,
        boolean isDeleted,
        String personnelCode,
        LocalDate hireDate,
        EmployeeStatus status,
        UUID personId,
        UUID departmentId,
        UUID positionId,
        Instant createdAt,
        String createdBy,
        Instant lastModifiedAt,
        String lastModifiedBy,
        Long version
) {
}