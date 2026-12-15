package com.mftplus.hr.attendances.dto.ShiftAssignment;

import com.mftplus.hr.attendances.model.AttendanceRecord;
import com.mftplus.hr.attendances.model.Shift;
import com.mftplus.hr.attendances.model.ShiftAssignment;

import java.time.LocalDate;
import java.util.UUID;

/**
 * پاسخ API برای یک تخصیص شیفت.
 *
 * <p>نمای فقط‌خواندنی {@link ShiftAssignment} است که به کلاینت برگردانده
 * می‌شود تا Entity مستقیماً بیرون نرود. تخصیص شیفت فقط با شناسه می‌آید.
 *
 * @param id شناسه یکتای سابقه
 * @param isDeleted آیا سابقه حذف (منطقی) شده است
 * @param workDate تاریخ روز کاری
 * @param shift شیفت این تخصیص
 * @param employeeId شناسه کارمند این تخصیص شیفت
 * @param attendanceRecord وضعیت حضور و غیاب این شیفت
 *
 * @author siyavash-afeilyzadeh
 * @since 1.0.0
 * @see ShiftAssignmentRequest
 * @see ShiftAssignment
 */
public record ShiftAssignmentResponse(
        UUID id,
        boolean isDeleted,
        LocalDate workDate,
        Shift shift,
        UUID employeeId,
        AttendanceRecord attendanceRecord
) {
    public static ShiftAssignmentResponse from(ShiftAssignment shiftAssignment) {
        return new ShiftAssignmentResponse(
                shiftAssignment.getId(),
                shiftAssignment.isDeleted(),
                shiftAssignment.getWorkDate(),
                shiftAssignment.getShift(),
                shiftAssignment.getEmployeeId(),
                shiftAssignment.getAttendanceRecord()
        );
    }
}
