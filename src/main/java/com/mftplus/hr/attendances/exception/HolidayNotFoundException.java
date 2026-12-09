package com.mftplus.hr.attendances.exception;

import java.util.UUID;

/**
 * این کلاس استثنای مربوط به پیدا نشدن اطلاعات روزهای تعطیل را مدیریت می‌کند.
 * در صورت عدم یافتن روز تعطیل بر اساس شناسه یا وقوع خطای اختصاصی استفاده می‌شود.
 * از کلاس RuntimeException برای مدیریت خطاهای زمان اجرا ارث‌بری می‌کند.
 */
public class HolidayNotFoundException extends RuntimeException {

    // سازنده دریافت پیام خطای اختصاصی
    public HolidayNotFoundException(String message) {
        super(message);
    }

    // سازنده دریافت شناسه روز تعطیل
    public HolidayNotFoundException(UUID id) {
        super(("Holiday with id " + id + " not found"));
    }
}
