package com.mftplus.hr.attendances.exception;

import java.util.UUID;

/**
 * این کلاس استثنای مربوط به پیدا نشدن درخواست‌های مرخصی را مدیریت می‌کند.
 * در صورت عدم یافتن درخواست مرخصی بر اساس شناسه یا وقوع خطای اختصاصی استفاده می‌شود.
 * از کلاس RuntimeException برای مدیریت خطاهای زمان اجرا ارث‌بری می‌کند.
 */
public class LeaveRequestNotFoundException extends RuntimeException {

    // سازنده دریافت پیام خطای اختصاصی
    public LeaveRequestNotFoundException(String message) {
        super(message);
    }

    // سازنده دریافت شناسه درخواست مرخصی
    public LeaveRequestNotFoundException(UUID id) {
        super(("Leave Request with id " + id + " not found"));
    }
}
