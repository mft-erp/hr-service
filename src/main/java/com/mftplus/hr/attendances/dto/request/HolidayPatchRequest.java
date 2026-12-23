package com.mftplus.hr.attendances.dto.request;

import com.mftplus.hr.attendances.dto.response.HolidayResponse;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

/**
 * درخواست ویرایش جزئی (PATCH) یک تعطیلی.
 *
 * <p>همه فیلدها اختیاری هستند و فقط فیلدهایی که مقدار دارند باید اعمال شوند؛
 *
 * @param date تاریخ روز تعطیل
 * @param title عنوان روز تعطیلی، حداکثر 100 کاراکتر
 *
 * @author siyavash-afeilyzadeh
 * @since 1.0.0
 * @see HolidayRequest
 * @see HolidayResponse
 * @see com.mftplus.hr.attendances.model.Holiday
 */
public record HolidayPatchRequest(

        @Schema(example = "2026-12-14")
        LocalDate date,

        @Size(max = 100, message = "Maximum length is 100")
        @Schema(example = "Morning Shift")
        String title
) {
}
