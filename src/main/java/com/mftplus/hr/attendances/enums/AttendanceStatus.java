package com.mftplus.hr.attendances.enums;

/**
 * وضعیت حضور و غیاب کارکنان را در یک روز کاری مشخص می‌کند.
 */
public enum AttendanceStatus {

    PRESENT,    // حضور ثبت شده
    ABSENT,     // غیبت
    INCOMPLETE, // ثبت ناقص ورود یا خروج
    ON_LEAVE,   // استفاده از مرخصی تأییدشده
    HOLIDAY,    // تعطیلی رسمی یا سازمانی
    DAY_OFF     // روز غیرکاری طبق برنامه شیفت
}
