package com.mftplus.hr.attendances.enums;

/**
 * انواع مرخصی قابل استفاده توسط کارکنان سازمان را مشخص می‌کند.
 *
 * <p>این مقدار در {@link com.mftplus.hr.attendances.model.LeaveRequest}
 * ذخیره می‌شود.
 *
 * @author siyavash-afeilyzadeh
 * @see com.mftplus.hr.attendances.model.LeaveRequest
 * @since 1.0.0
 */
public enum LeaveType {

    /**
     * مرخصی استحقاقی کارمند.
     */
    ANNUAL,

    /**
     * مرخصی استعلاجی کارمند.
     */
    SICK,

    /**
     * مرخصی بدون حقوق کارمند.
     */
    UNPAID,

    /**
     * مرخصی ساعتی کارمند.
     */
    HOURLY,

    /**
     * مرخصی اضطراری کارمند.
     */
    EMERGENCY,

    /**
     * مرخصی زایمان کارمند.
     */
    MATERNITY,

    /**
     * مرخصی پدر شدن کارمند.
     */
    PATERNITY,

    /**
     * مرخصی جبرانی کارمند.
     */
    COMPENSATORY
}
