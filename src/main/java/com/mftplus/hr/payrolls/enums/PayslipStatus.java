package com.mftplus.hr.payrolls.enums;

public enum PayslipStatus {

    DRAFT, // پیش نویس
    CALCULATED, // محاسبه شده
    PENDING_APPROVAL, // در انتظار تایید
    APPROVED, // تایید شده
    REJECTED, // رد شده
    PAID, // پرداخت شده
    CANCELLED // لغو شده
}
