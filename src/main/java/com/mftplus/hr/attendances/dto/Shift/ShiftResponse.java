package com.mftplus.hr.attendances.dto.Shift;

import com.mftplus.hr.attendances.model.Shift;
import com.mftplus.hr.attendances.model.ShiftAssignment;

import java.time.LocalTime;
import java.util.List;
import java.util.UUID;

/**
 * پاسخ API برای مشخصات یک شیفت.
 *
 * <p>نمای فقط‌خواندنی {@link Shift} است که به کلاینت برگردانده
 * می‌شود تا Entity مستقیماً بیرون نرود. تخصیص شیفت فقط با شناسه می‌آید.
 *
 * @param id شناسه یکتای سابقه
 * @param isDeleted آیا سابقه حذف (منطقی) شده است
 * @param name نام شیفت
 * @param startTime زمان آغاز شیفت
 * @param endTime زمان پایان شیفت
 * @param breakMinutes مدت زمان مجاز استراحت
 * @param graceMinutes مدت زمان تاخیر مجاز
 * @param active وضعیت فعال بودن شیفت
 * @param assignments شیفت های تحصیص یافته از این شیفت
 *
 * @author siyavash-afeilyzadeh
 * @since 1.0.0
 * @see ShiftRequest
 * @see Shift
 */
public record ShiftResponse(
        UUID id,
        boolean isDeleted,
        String name,
        LocalTime startTime,
        LocalTime endTime,
        Integer breakMinutes,
        Integer graceMinutes,
        Boolean active,
        List<ShiftAssignment> assignments
) {
    public static ShiftResponse from(Shift shift) {
        return new ShiftResponse(
                shift.getId(),
                shift.isDeleted(),
                shift.getName(),
                shift.getStartTime(),
                shift.getEndTime(),
                shift.getBreakMinutes(),
                shift.getGraceMinutes(),
                shift.getActive(),
                shift.getAssignments()
        );
    }
}
