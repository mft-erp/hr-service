package com.mftplus.hr.personnels.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.Instant;
import java.util.UUID;

/**
 * پاسخ اطلاعات پیوست قرارداد استخدامی.
 */
@Schema(description = "پاسخ اطلاعات پیوست قرارداد")
public record ContractAttachmentResponse(
        UUID id,
        boolean isDeleted,
        String fileName,
        String storageKey,
        UUID employmentContractId,
        Instant createdAt,
        String createdBy,
        Instant lastModifiedAt,
        String lastModifiedBy,
        Long version
) {
}