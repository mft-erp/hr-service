package com.mftplus.hr.personnels.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.Instant;
import java.util.UUID;

/**
 * پاسخ اطلاعات سمت شغلی.
 */
@Schema(description = "پاسخ اطلاعات سمت شغلی")
public record PositionResponse(
        UUID id,
        boolean isDeleted,
        String title,
        String description,
        boolean active,
        Instant createdAt,
        String createdBy,
        Instant lastModifiedAt,
        String lastModifiedBy,
        Long version
) {
}