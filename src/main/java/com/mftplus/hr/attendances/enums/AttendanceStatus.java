package com.mftplus.hr.attendances.enums;

/**
 * وضعیت حضور و غیاب یک کارمند در یک روز کاری.
 *
 * <p>این مقدار در {@link com.mftplus.hr.attendances.model.AttendanceRecord}
 * ذخیره می‌شود.
 *
 * @author siyavash-afeilyzadeh
 * @see com.mftplus.hr.attendances.model.AttendanceRecord
 * @since 1.0.0
 */
public enum AttendanceStatus {

    /**
     * حضور ثبت شده است.
     */
    PRESENT,

    /**
     * کارمند غایب بوده است.
     */
    ABSENT,

    /**
     * ورود یا خروج به‌صورت ناقص ثبت شده است.
     */
    INCOMPLETE,

    /**
     * کارمند از مرخصی تأییدشده استفاده کرده است.
     */
    ON_LEAVE,

    /**
     * روز تعطیلی رسمی یا سازمانی است.
     */
    HOLIDAY,

    /**
     * روز غیرکاری طبق برنامه شیفت است.
     */
    DAY_OFF
}
