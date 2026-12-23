package com.mftplus.hr.attendances.dto.request;

import com.mftplus.hr.attendances.dto.response.AttendanceRecordResponse;
import com.mftplus.hr.attendances.enums.AttendanceStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

/**
 * <p>  درخواست ایجاد یک سابقه حضور و غیاب.
 *
 * <p>همه فیلدها به‌جز {@code checkIn} و {@code checkOut} اجباری هستند. این دو
 * اختیاری‌اند و {@code null} بودنشان یعنی ورود یا خروج ثبت نشده است. دقایق باید
 * صفر یا مثبت باشند.
 *
 * <p> برای ویرایش جزئی از {@link AttendanceRecordPatchRequest}استفاده کنید.
 *
 * @param workDate تاریخ روز کاری، اجباری
 * @param checkIn زمان ورود؛ اختیاری
 * @param checkOut زمان خروج؛ اختیاری
 * @param workedMinutes مجموع دقایق کارکرد، اجباری و صفر یا مثبت
 * @param lateMinutes مجموع دقایق تأخیر، اجباری و صفر یا مثبت
 * @param overtimeMinutes مجموع دقایق اضافه‌کاری، اجباری و صفر یا مثبت
 * @param status وضعیت حضور و غیاب، اجباری
 * @param employeeId شناسه کارمند، اجباری
 * @param shiftAssignmentId شناسه تخصیص شیفت، اجباری
 *
 * @author siyavash-afeilyzadeh
 * @since 1.0.0
 * @see AttendanceRecordPatchRequest
 * @see AttendanceRecordResponse
 * @see com.mftplus.hr.attendances.model.AttendanceRecord
 */
public record AttendanceRecordRequest(

        @NotNull(message = "Work date is required")
        @Schema(example = "2026-12-14")
        LocalDate workDate,

        @Schema(example = "2026-12-14T08:00:00Z")
        Instant checkIn,

        @Schema(example = "2026-12-14T16:30:00Z")
        Instant checkOut,

        @NotNull(message = "Worked minutes are required")
        @PositiveOrZero(message = "Worked minutes cannot be negative")
        @Schema(example = "480")
        Integer workedMinutes,

        @NotNull(message = "Late minutes are required")
        @PositiveOrZero(message = "Late minutes cannot be negative")
        @Schema(example = "15")
        Integer lateMinutes,

        @NotNull(message = "Overtime minutes are required")
        @PositiveOrZero(message = "Overtime minutes cannot be negative")
        @Schema(example = "30")
        Integer overtimeMinutes,

        @NotNull(message = "Attendance status is required")
        @Schema(example = "PRESENT")
        AttendanceStatus status,

        @NotNull(message = "Employee ID is required")
        @Schema(example = "550e8400-e29b-41d4-a716-446655440000")
        UUID employeeId,

        @NotNull(message = "Shift assignment is required")
        @Schema(description = "Shift assignment ID")
        UUID shiftAssignmentId
) {
}
