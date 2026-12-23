package com.mftplus.hr.attendances.dto.request;

import com.mftplus.hr.attendances.dto.response.HolidayResponse;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

/**
 * <p>  درخواست ایجاد یک تعطیلی.
 *
 * <p> برای ویرایش جزئی از {@link HolidayPatchRequest}استفاده کنید.
 *
 * @param date تاریخ روز تعطیل، اجباری
 * @param title عنوان روز تعطیلی، حداکثر 100 کاراکتر، اجباری بودن
 *
 * @author siyavash-afeilyzadeh
 * @since 1.0.0
 * @see HolidayPatchRequest
 * @see HolidayResponse
 * @see com.mftplus.hr.attendances.model.Holiday
 */
public record HolidayRequest(

        @NotNull(message = "Holiday date is required")
        @Schema(example = "2026-12-14")
        LocalDate date,

        @NotBlank(message = "Title is required")
        @Size(max = 100, message = "Maximum length is 100")
        @Schema(example = "Morning Shift")
        String title
) {
}
