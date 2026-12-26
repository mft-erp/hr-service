package com.mftplus.hr.personnels.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

/**
 * DTO نمایش اطلاعات هویتی و تماس شخص.
 */
@Schema(description = "پاسخ اطلاعات هویتی و تماس شخص")
public record PersonResponse(

        @Schema(example = "550e8400-e29b-41d4-a716-446655440000")
        UUID id,

        boolean isDeleted,

        @Schema(example = "Ali")
        String firstName,

        @Schema(example = "Ahmadi")
        String lastName,

        @Schema(example = "1234567890")
        String nationalCode,

        @Schema(example = "2000-05-15")
        LocalDate birthDate,

        @Schema(example = "09123456789")
        String mobile,

        @Schema(example = "ali@example.com")
        String email,

        @Schema(example = "Tehran, Iran")
        String address,

        @Schema(example = "2026-12-25T10:30:00Z")
        Instant createdAt,

        @Schema(example = "admin")
        String createdBy,

        @Schema(example = "2026-12-25T11:00:00Z")
        Instant lastModifiedAt,

        @Schema(example = "admin")
        String lastModifiedBy,

        @Schema(example = "0")
        Long version

) {
}