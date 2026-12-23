package com.mftplus.hr.attendances.dto.request;

import com.mftplus.hr.attendances.dto.response.ShiftResponse;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

import java.time.LocalTime;
import java.util.List;
import java.util.UUID;

/**
 * <p>درخواست ایجاد یک شیفت کاری.
 *
 * <p>  برای ویرایش جزئی از {@link ShiftPatchRequest} استفاده کنید.
 *
 * @param name نام شیفت، اجباری و حداکثر 50 کاراکتر
 * @param startTime زمان شروع شیفت، اجباری
 * @param endTime زمان پایان شیفت، اجباری
 * @param breakMinutes مجموع دقایق استراحت در شیفت، اجباری و صفر یا مثبت
 * @param graceMinutes مهلت مجاز تأخیر (به دقیقه) که تا آن تأخیر حساب نمی‌شود،
 *                     اجباری و صفر یا مثبت
 * @param active آیا شیفت فعال است، اجباری
 * @param assignmentIds شناسه تخصیص‌های شیفت ({@code ShiftAssignment}) مرتبط با
 *                      این شیفت؛ اجباری ولی می‌تواند خالی باشد
 *
 * @author siyavash-afeilyzadeh
 * @since 1.0.0
 * @see ShiftPatchRequest
 * @see ShiftResponse
 * @see com.mftplus.hr.attendances.model.Shift
 */
public record ShiftRequest(

        @NotBlank(message = "Shift name is required")
        @Size(max = 50, message = "Maximum length is 50")
        @Schema(example = "Morning Shift")
        String name,

        @NotNull(message = "Start time is required")
        @Schema(type = "string", example = "08:00:00")
        LocalTime startTime,

        @NotNull(message = "End time is required")
        @Schema(type = "string", example = "16:00:00")
        LocalTime endTime,

        @NotNull(message = "Break minutes are required")
        @PositiveOrZero(message = "Break minutes cannot be negative")
        @Schema(example = "60")
        Integer breakMinutes,

        @NotNull(message = "Grace minutes are required")
        @PositiveOrZero(message = "Grace minutes cannot be negative")
        @Schema(example = "15")
        Integer graceMinutes,

        @NotNull(message = "Active status is required")
        @Schema(example = "true")
        Boolean active,

        @NotNull(message = "Assignments are required")
        @Schema(
                description = "List of shift assignment IDs",
                example = "[\"550e8400-e29b-41d4-a716-446655440000\"]"
        )
        List<UUID> assignmentIds
) {
}
