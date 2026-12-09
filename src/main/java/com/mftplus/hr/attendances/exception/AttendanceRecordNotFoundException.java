package com.mftplus.hr.attendances.exception;

import java.util.UUID;

/**
 * این کلاس استثنای مربوط به پیدا نشدن سوابق حضور و غیاب را مدیریت می‌کند.
 * در صورت عدم یافتن رکورد حضور و غیاب بر اساس شناسه یا وقوع خطای اختصاصی استفاده می‌شود.
 * از کلاس RuntimeException برای مدیریت خطاهای زمان اجرا ارث‌بری می‌کند.
 */
public class AttendanceRecordNotFoundException extends RuntimeException {

    // سازنده دریافت پیام خطای اختصاصی
    public AttendanceRecordNotFoundException(String message) {
        super(message);
    }

    // سازنده دریافت شناسه رکورد حضور و غیاب
    public AttendanceRecordNotFoundException(UUID id) {
        super("Attendance Record with id " + id + " not found");
    }
}
