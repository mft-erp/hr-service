package com.mftplus.hr.attendances.dto.response;

import com.mftplus.hr.attendances.dto.request.LeaveRequestRequest;
import com.mftplus.hr.attendances.enums.LeaveStatus;
import com.mftplus.hr.attendances.enums.LeaveType;
import com.mftplus.hr.attendances.model.LeaveRequest;

import java.time.LocalDate;
import java.util.UUID;

/**
 * پاسخ API برای یک درخواست مرخصی.
 *
 * <p>نمای فقط‌خواندنی {@link LeaveRequest} است که به کلاینت برگردانده
 * می‌شود تا Entity مستقیماً بیرون نرود. تخصیص شیفت فقط با شناسه می‌آید.
 *
 * @param id شناسه یکتای سابقه
 * @param isDeleted آیا سابقه حذف (منطقی) شده است
 * @param startDate تاریخ شروع مرخصی
 * @param endDate تاریخ اتمام مرخصی
 * @param reason علت درخواست مرخصی
 * @param employeeId شناسه کارمند درخواست کننده
 * @param approvedByUserId شناسه کاربر تأیید کننده مرخصی
 * @param type نوع مرخصی درخواستی
 * @param status وضعیت تأییده درخواست مرخصی
 *
 * @author siyavash-afeilyzadeh
 * @since 1.0.0
 * @see LeaveRequestRequest
 * @see LeaveRequest
 */
public record LeaveRequestResponse(
        UUID id,
        boolean isDeleted,
        LocalDate startDate,
        LocalDate endDate,
        String reason,
        UUID employeeId,
        UUID approvedByUserId,
        LeaveType type,
        LeaveStatus status
        ) {
}
