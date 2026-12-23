package com.mftplus.hr.attendances.dto.request;

import com.mftplus.hr.attendances.dto.response.AttendanceRecordResponse;
import com.mftplus.hr.attendances.enums.AttendanceStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.PositiveOrZero;

import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

/**
 * درخواست ویرایش جزئی (PATCH) یک سابقه حضور و غیاب.
 *
 * <p>همه فیلدها اختیاری هستند و فقط فیلدهایی که مقدار دارند باید اعمال شوند؛
 * فیلد {@code null} یعنی «تغییر نده». دقایق در صورت ارسال باید صفر یا مثبت باشند.
 *
 * @param workDate تاریخ روز کاری
 * @param checkIn زمان ورود
 * @param checkOut زمان خروج
 * @param workedMinutes مجموع دقایق کارکرد، صفر یا مثبت
 * @param lateMinutes مجموع دقایق تأخیر، صفر یا مثبت
 * @param overtimeMinutes مجموع دقایق اضافه‌کاری، صفر یا مثبت
 * @param status وضعیت حضور و غیاب
 * @param employeeId شناسه کارمند
 * @param shiftAssignmentId شناسه تخصیص شیفت
 *
 * @author siyavash-afeilyzadeh
 * @since 1.0.0
 * @see AttendanceRecordRequest
 * @see AttendanceRecordResponse
 * @see com.mftplus.hr.attendances.model.AttendanceRecord
 */
public record AttendanceRecordPatchRequest(

        @Schema(example = "2026-12-14")
        LocalDate workDate,

        @Schema(example = "2026-12-14T08:00:00Z")
        Instant checkIn,

        @Schema(example = "2026-12-14T16:30:00Z")
        Instant checkOut,

        @PositiveOrZero(message = "Worked minutes cannot be negative")
        @Schema(example = "480")
        Integer workedMinutes,

        @PositiveOrZero(message = "Late minutes cannot be negative")
        @Schema(example = "15")
        Integer lateMinutes,

        @PositiveOrZero(message = "Overtime minutes cannot be negative")
        @Schema(example = "30")
        Integer overtimeMinutes,

        @Schema(example = "PRESENT")
        AttendanceStatus status,

        @Schema(example = "550e8400-e29b-41d4-a716-446655440000")
        UUID employeeId,

        @Schema(description = "Shift assignment ID")
        UUID shiftAssignmentId
) {
}
