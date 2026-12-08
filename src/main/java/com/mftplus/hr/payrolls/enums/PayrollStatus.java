package com.mftplus.hr.payrolls.enums;

public enum PayrollStatus {

    OPEN, // دوره ایجاد شده و آماده پردازش است.
    PROCESSING, // محاسبات حقوق در حال انجام است.
    CALCULATED, // محاسبات حقوق انجام شده است.
    APPROVED, // نتایج محاسبات تأیید شده‌اند.
    PAID, // پرداخت حقوق انجام شده است.
    CLOSED, // دوره حقوقی بسته شده است.
    CANCELLED // دوره لغو شده است.
}
