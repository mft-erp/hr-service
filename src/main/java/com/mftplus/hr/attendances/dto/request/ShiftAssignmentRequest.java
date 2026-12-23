package com.mftplus.hr.attendances.dto.request;

import com.mftplus.hr.attendances.dto.response.ShiftAssignmentResponse;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.util.UUID;

/**
 * <p> درخواست ایجاد یک تخصیص شیفت.
 *
 * <p> برای ویرایش جزئی از {@link ShiftAssignmentPatchRequest} استفاده کنید.
 *
 * @param workDate تاریخ روز کاری، اجباری
 * @param shiftId شناسه شیفت، اجباری
 * @param employeeId شناسه کارمند، اجباری
 * @param attendanceRecordId شناسه سابقه حضور و غیاب، اجباری
 *
 * @author siyavash-afeilyzadeh
 * @since 1.0.0
 * @see ShiftAssignmentPatchRequest
 * @see ShiftAssignmentResponse
 * @see com.mftplus.hr.attendances.model.ShiftAssignment
 */
public record ShiftAssignmentRequest(

        @NotNull(message = "Work date is required")
        @Schema(example = "2026-12-14")
        LocalDate workDate,

        @NotNull(message = "Shift ID is required")
        @Schema(example = "550e8400-e29b-41d4-a716-446655440002")
        UUID shiftId,

        @NotNull(message = "Employee ID is required")
        @Schema(example = "550e8400-e29b-41d4-a716-446655440002")
        UUID employeeId,

        @NotNull(message = "Attendance record ID is required")
        @Schema(example = "550e8400-e29b-41d4-a716-446655440002")
        UUID attendanceRecordId
) {
}
