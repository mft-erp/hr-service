package com.mftplus.hr.attendances.dto.Holiday;

import com.mftplus.hr.attendances.model.Holiday;

import java.time.LocalDate;
import java.util.UUID;

/**
 * پاسخ API برای یک روز تعطیل.
 *
 * <p>نمای فقط‌ خواندنی {@link Holiday} است که به کلاینت برگردانده
 * می‌شود تا Entity مستقیماً بیرون نرود. تخصیص تعطیلی فقط با شناسه می‌آید.
 *
 * @param id شناسه یکتای سابقه
 * @param isDeleted آیا سابقه حذف (منطقی) شده است
 * @param date تاریخ روز تعطیل
 * @param title عنوان روز تعطیل یا {@code null} اگر ثبت نشده باشد
 *
 * @author siyavash-afeilyzadeh
 * @since 1.0.0
 * @see HolidayRequest
 * @see Holiday
 */
public record HolidayResponse(
        UUID id,
        boolean isDeleted,
        LocalDate date,
        String title
) {
    public static HolidayResponse from(Holiday holiday) {
        return new HolidayResponse(
                holiday.getId(),
                holiday.isDeleted(),
                holiday.getDate(),
                holiday.getTitle()
        );
    }
}
