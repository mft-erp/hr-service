package com.mftplus.hr.attendances.dto.request;

import com.mftplus.hr.attendances.dto.response.ShiftResponse;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

import java.time.LocalTime;
import java.util.List;
import java.util.UUID;

/**
 * درخواست ویرایش جزئی (PATCH) یک شیفت.
 *
 * <p>همه فیلدها اختیاری هستند و فقط فیلدهایی که مقدار دارند باید اعمال شوند؛
 *
 * @param name نام شیفت، اجباری و حداکثر 50 کاراکتر
 * @param startTime زمان شروع شیفت
 * @param endTime زمان پایان شیفت
 * @param breakMinutes مجموع دقایق استراحت در شیفت و صفر یا مثبت
 * @param graceMinutes مهلت مجاز تأخیر (به دقیقه) که تا آن تأخیر حساب نمی‌شود
 *           و صفر یا مثبت
 * @param active آیا شیفت فعال است
 * @param assignmentIds شناسه تخصیص‌های شیفت ({@code ShiftAssignment}) مرتبط با
 *                      این شیفت
 *
 * @author siyavash-afeilyzadeh
 * @since 1.0.0
 * @see ShiftRequest
 * @see ShiftResponse
 * @see com.mftplus.hr.attendances.model.Shift
 */
public record ShiftPatchRequest(

        @Size(max = 50, message = "Maximum length is 50")
        @Schema(example = "Morning Shift")
        String name,

        @Schema(type = "string", example = "08:00:00")
        LocalTime startTime,

        @Schema(type = "string", example = "16:00:00")
        LocalTime endTime,

        @PositiveOrZero(message = "Break minutes cannot be negative")
        @Schema(example = "60")
        Integer breakMinutes,

        @PositiveOrZero(message = "Grace minutes cannot be negative")
        @Schema(example = "15")
        Integer graceMinutes,

        @Schema(example = "true")
        Boolean active,

        @Schema(
                description = "List of shift assignment IDs",
                example = "[\"550e8400-e29b-41d4-a716-446655440000\"]"
        )
        List<UUID> assignmentIds
) {
}
