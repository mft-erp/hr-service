package com.mftplus.hr.attendances.exception;

import java.util.UUID;

/**
 * این کلاس استثنای مربوط به پیدا نشدن اطلاعات تخصیص شیفت را مدیریت می‌کند.
 * در صورت عدم یافتن تخصیص شیفت بر اساس شناسه یا وقوع خطای اختصاصی استفاده می‌شود.
 * از کلاس RuntimeException برای مدیریت خطاهای زمان اجرا ارث‌بری می‌کند.
 */
public class ShiftAssignmentNotFoundException extends RuntimeException {

    // سازنده دریافت پیام خطای اختصاصی
    public ShiftAssignmentNotFoundException(String message) {
        super(message);
    }

    // سازنده دریافت شناسه تخصیص شیفت
    public ShiftAssignmentNotFoundException(UUID id) {
        super("Shift Assignment with id " + id + " not found");
    }
}
