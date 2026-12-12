package com.mftplus.hr.payrolls.enums;

/**
 *وضعیت و چرخه حیات یک دوره حقوق و دستمزد
 */

public enum PayrollStatus {

    OPEN, // دوره ایجاد شده و آماده پردازش است.
    PROCESSING, // محاسبات حقوق در حال انجام و پردازش است.
    CALCULATED, // محاسبات حقوق انجام شده است.
    APPROVED, // نتایج محاسبات تأیید شده‌اند.
    PAID, // پرداخت حقوق انجام شده است.
    CLOSED, // دوره حقوقی بسته شده است.
    CANCELLED // دوره لغو شده است.
}
