package com.mftplus.hr.attendances.dto.request;

import com.mftplus.hr.attendances.dto.response.ShiftAssignmentResponse;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDate;
import java.util.UUID;

/**
 * درخواست ویرایش جزئی (PATCH) یک تخصیص شیفت.
 *
 * <p>همه فیلدها اختیاری هستند و فقط فیلدهایی که مقدار دارند باید اعمال شوند؛
 *
 * @param workDate تاریخ روز کاری
 * @param shiftId شناسه شیفت
 * @param employeeId شناسه کارمند
 * @param attendanceRecordId شناسه سابقه حضور و غیاب
 *
 * @author siyavash-afeilyzadeh
 * @since 1.0.0
 * @see ShiftAssignmentRequest
 * @see ShiftAssignmentResponse
 * @see com.mftplus.hr.attendances.model.ShiftAssignment
 */
public record ShiftAssignmentPatchRequest(

        @Schema(example = "2026-12-14")
        LocalDate workDate,

        @Schema(example = "550e8400-e29b-41d4-a716-446655440002")
        UUID shiftId,

        @Schema(example = "550e8400-e29b-41d4-a716-446655440002")
        UUID employeeId,

        @Schema(example = "550e8400-e29b-41d4-a716-446655440002")
        UUID attendanceRecordId
) {
}
