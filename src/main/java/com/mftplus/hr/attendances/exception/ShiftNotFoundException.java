package com.mftplus.hr.attendances.exception;

import java.util.UUID;

/**
 * این کلاس استثنای مربوط به پیدا نشدن اطلاعات شیفت‌های کاری را مدیریت می‌کند.
 * در صورت عدم یافتن شیفت بر اساس شناسه یا وقوع خطای اختصاصی استفاده می‌شود.
 * از کلاس RuntimeException برای مدیریت خطاهای زمان اجرا ارث‌بری می‌کند.
 */
public class ShiftNotFoundException extends RuntimeException {

    // سازنده دریافت پیام خطای اختصاصی
    public ShiftNotFoundException(String message) {
        super(message);
    }

    // سازنده دریافت شناسه شیفت
    public ShiftNotFoundException(UUID id) {
        super("Shift with id " + id + " not found");
    }
}
