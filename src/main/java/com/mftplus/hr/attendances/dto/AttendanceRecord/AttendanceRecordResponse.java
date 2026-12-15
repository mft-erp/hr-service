package com.mftplus.hr.attendances.dto.AttendanceRecord;

import com.mftplus.hr.attendances.enums.AttendanceStatus;
import com.mftplus.hr.attendances.model.AttendanceRecord;

import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

/**
 * پاسخ API برای یک سابقه حضور و غیاب.
 *
 * <p>نمای فقط‌خواندنی {@link AttendanceRecord} است که به کلاینت برگردانده
 * می‌شود تا Entity مستقیماً بیرون نرود. تخصیص شیفت فقط با شناسه می‌آید.
 *
 * @param id شناسه یکتای سابقه
 * @param isDeleted آیا سابقه حذف (منطقی) شده است
 * @param workDate تاریخ روز کاری
 * @param checkIn زمان ورود یا {@code null} اگر ثبت نشده باشد
 * @param checkOut زمان خروج یا {@code null} اگر ثبت نشده باشد
 * @param workedMinutes مجموع دقایق کارکرد
 * @param lateMinutes مجموع دقایق تأخیر
 * @param overtimeMinutes مجموع دقایق اضافه‌کاری
 * @param status وضعیت حضور و غیاب
 * @param employeeId شناسه کارمند
 * @param shiftAssignmentId شناسه تخصیص شیفت
 *
 * @author siyavash-afeilyzadeh
 * @since 1.0.0
 * @see AttendanceRecordRequest
 * @see AttendanceRecord
 */
public record AttendanceRecordResponse(
        UUID id,
        boolean isDeleted,
        LocalDate workDate,
        Instant checkIn,
        Instant checkOut,
        Integer workedMinutes,
        Integer lateMinutes,
        Integer overtimeMinutes,
        AttendanceStatus status,
        UUID employeeId,
        UUID shiftAssignmentId
        ) {

        public static AttendanceRecordResponse from(AttendanceRecord attendanceRecord) {
                return new AttendanceRecordResponse(
                        attendanceRecord.getId(),
                        attendanceRecord.isDeleted(),
                        attendanceRecord.getWorkDate(),
                        attendanceRecord.getCheckIn(),
                        attendanceRecord.getCheckOut(),
                        attendanceRecord.getWorkedMinutes(),
                        attendanceRecord.getLateMinutes(),
                        attendanceRecord.getOvertimeMinutes(),
                        attendanceRecord.getStatus(),
                        attendanceRecord.getEmployeeId(),
                        attendanceRecord.getShiftAssignment().getId()
                );
        }
}
