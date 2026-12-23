package com.mftplus.hr.attendances.dto.request;

import com.mftplus.hr.attendances.dto.response.LeaveRequestResponse;
import com.mftplus.hr.attendances.enums.LeaveStatus;
import com.mftplus.hr.attendances.enums.LeaveType;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;
import java.util.UUID;

/**
 * درخواست ویرایش جزئی (PATCH) یک درخواست مرخصی.
 *
 * <p>همه فیلدها اختیاری هستند و فقط فیلدهایی که مقدار دارند باید اعمال شوند؛
 *
 * @param startDate تاریخ شروع مرخصی
 * @param endDate تاریخ پایان مرخصی
 * @param reason علت مرخصی، حداکثر 100 کاراکتر
 * @param employeeId شناسه کارمند
 * @param approvedByUserId شناسه کاربر تأیید کننده مرخصی
 * @param type نوع مرخصی
 * @param status وضعیت تأییده مرخصی
 *
 * @author siyavash-afeilyzadeh
 * @since 1.0.0
 * @see LeaveRequestRequest
 * @see LeaveRequestResponse
 * @see com.mftplus.hr.attendances.model.LeaveRequest
 */
public record LeaveRequestPatchRequest(

        @Schema(example = "2026-12-14")
        LocalDate startDate,

        @Schema(example = "2026-12-14")
        LocalDate endDate,

        @Size(max = 100, message = "Maximum length is 100")
        @Schema(example = "For Headache")
        String reason,

        @Schema(example = "550e8400-e29b-41d4-a716-446655440000")
        UUID employeeId,

        @Schema(example = "550e8400-e29b-41d4-a716-446655440000")
        UUID approvedByUserId,

        @Schema(example = "SICK")
        LeaveType type,

        @Schema(example = "APPROVED")
        LeaveStatus status
) {
}
