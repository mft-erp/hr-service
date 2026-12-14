package com.mftplus.hr.attendances.dto;

import org.springframework.data.domain.Page;

import java.util.List;

/**
 * پاسخ صفحه‌بندی‌شده عمومی که برای همه API های لیستی استفاده می‌شود.
 *
 * <p>این record اطلاعات {@link Page} در Spring Data را به قالبی ساده و مستقل
 * از Spring تبدیل می‌کند، تا ساختار JSON پاسخ با تغییر نسخه Spring عوض نشود.
 *
 * @param <T> نوع آیتم‌های هر صفحه
 * @param content آیتم‌های همین صفحه
 * @param page شماره صفحه فعلی، از صفر شروع می‌شود
 * @param size حداکثر تعداد آیتم در هر صفحه
 * @param totalElements تعداد کل آیتم‌ها در همه صفحه‌ها
 * @param totalPages تعداد کل صفحه‌ها
 * @param first {@code true} اگر این صفحه اولین صفحه باشد
 * @param last {@code true} اگر این صفحه آخرین صفحه باشد
 *
 * @author siyavash-afeilyzadeh
 * @since 1.0.0
 * @see Page
 */
public record PageResponse<T> (
        List<T> content,
        int page,
        int size,
        long totalElements,
        int totalPages,
        boolean first,
        boolean last
) {

    /**
     * یک {@link Page} را به {@code PageResponse} تبدیل می‌کند.
     *
     * @param page صفحه‌ای که از ریپازیتوری یا سرویس برگشته، نباید {@code null} باشد
     * @param <T> نوع آیتم‌های صفحه
     * @return پاسخ معادل، هرگز {@code null} نیست
     */
    public static <T> PageResponse<T> from(Page<T> page) {

        return new PageResponse<>(
                page.getContent(),
                page.getNumber(),
                page.getSize(),
                page.getTotalElements(),
                page.getTotalPages(),
                page.isFirst(),
                page.isLast()
        );
    }
}
