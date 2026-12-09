package com.mftplus.hr.attendances.enums;

/**
 * وضعیت بررسی و گردش کار درخواست‌های مرخصی کارکنان را مشخص می‌کند.
 */
public enum LeaveStatus {

    PENDING,   // در انتظار بررسی
    APPROVED,  // تأیید شده
    REJECTED,  // رد شده
    CANCELLED, // لغو شده
    WITHDRAWN  // پس گرفته شده توسط متقاضی
}
