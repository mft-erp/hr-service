package com.mftplus.hr.personnels.enums;

// وضعیت‌های ممکن برای قرارداد استخدامی
public enum ContractStatus {

    // قرارداد هنوز نهایی نشده است
    DRAFT,

    // قرارداد فعال و در حال اجرا است
    ACTIVE,

    // مدت قرارداد به پایان رسیده است
    EXPIRED,

    // قرارداد پیش از موعد یا طبق تصمیم مربوطه خاتمه یافته است
    TERMINATED
}