package com.mftplus.hr.personnels.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.Instant;
import java.util.UUID;

/**
 * پاسخ اطلاعات دپارتمان.
 */
@Schema(description = "پاسخ اطلاعات دپارتمان")
public record DepartmentResponse(
        UUID id,
        boolean isDeleted,
        String code,
        String name,
        String description,
        boolean active,
        UUID parentId,
        UUID managerId,
        Instant createdAt,
        String createdBy,
        Instant lastModifiedAt,
        String lastModifiedBy,
        Long version
) {
}