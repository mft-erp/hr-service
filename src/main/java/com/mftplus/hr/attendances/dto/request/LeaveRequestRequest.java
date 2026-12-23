package com.mftplus.hr.attendances.dto.request;

import com.mftplus.hr.attendances.dto.response.LeaveRequestResponse;
import com.mftplus.hr.attendances.enums.LeaveStatus;
import com.mftplus.hr.attendances.enums.LeaveType;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;
import java.util.UUID;

/**
 * <p>  درخواست ایجاد یک درخواست مرخصی.
 *
 * <p> برای ویرایش جزئی از {@link LeaveRequestPatchRequest}استفاده کنید.
 *
 * @param startDate تاریخ شروع مرخصی، اجباری
 * @param endDate تاریخ پایان مرخصی، اجباری
 * @param reason علت مرخصی، حداکثر 100 کاراکتر، اجباری
 * @param employeeId شناسه کارمند، اجباری
 * @param approvedByUserId شناسه کاربر تأیید کننده مرخصی، اجباری
 * @param type نوع مرخصی، اجباری
 * @param status وضعیت تأییده مرخصی، اجباری
 *
 * @author siyavash-afeilyzadeh
 * @since 1.0.0
 * @see LeaveRequestPatchRequest
 * @see LeaveRequestResponse
 * @see com.mftplus.hr.attendances.model.LeaveRequest
 */
public record LeaveRequestRequest(

        @NotNull(message = "Start date is required")
        @Schema(example = "2026-12-14")
        LocalDate startDate,

        @NotNull(message = "End date is required")
        @Schema(example = "2026-12-14")
        LocalDate endDate,

        @NotBlank(message = "Reason is required")
        @Size(max = 100, message = "Maximum length is 100")
        @Schema(example = "For Headache")
        String reason,

        @NotNull(message = "Employee ID is required")
        @Schema(example = "550e8400-e29b-41d4-a716-446655440000")
        UUID employeeId,

        @NotNull(message = "User ID is required")
        @Schema(example = "550e8400-e29b-41d4-a716-446655440000")
        UUID approvedByUserId,

        @NotNull(message = "LeaveRequest type is required")
        @Schema(example = "SICK")
        LeaveType type,

        @NotNull(message = "LeaveRequest status is required")
        @Schema(example = "APPROVED")
        LeaveStatus status
) {
}
