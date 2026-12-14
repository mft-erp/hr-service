package com.mftplus.hr.attendances.enums;

/**
 * وضعیت بررسی و گردش کار درخواست‌های مرخصی کارکنان را مشخص می‌کند.
 *
 * <p>این مقدار در {@link com.mftplus.hr.attendances.model.LeaveRequest}
 * ذخیره می‌شود.
 *
 * @author siyavash-afeilyzadeh
 * @see com.mftplus.hr.attendances.model.LeaveRequest
 * @since 1.0.0
 */
public enum LeaveStatus {

    /**
     * مرخصی در انتظار بررسی است.
     */
    PENDING,

    /**
     * مرخصی تأیید شده است.
     */
    APPROVED,

    /**
     * مرخصی رد شده است.
     */
    REJECTED,

    /**
     * مرخصی لغو شده است.
     */
    CANCELLED,

    /**
     * مرخصی توسط متقاضی پس گرفته شده است.
     */
    WITHDRAWN
}
