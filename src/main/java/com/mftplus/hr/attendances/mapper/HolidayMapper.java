package com.mftplus.hr.attendances.mapper;

import com.mftplus.hr.attendances.dto.request.HolidayPatchRequest;
import com.mftplus.hr.attendances.dto.request.HolidayRequest;
import com.mftplus.hr.attendances.dto.response.HolidayResponse;
import com.mftplus.hr.attendances.model.Holiday;
import com.mftplus.hr.core.mapper.BaseMapper;
import org.mapstruct.*;

import java.util.List;

/**
 * نگاشت بین موجودیت {@link Holiday} و DTOهای مربوط به آن.
 *
 * <p>این Mapper مسئول تبدیل درخواست‌های ورودی به موجودیت تعطیلی،
 * تبدیل موجودیت تعطیلی به پاسخ API و اعمال تغییرات جزئی روی
 * موجودیت موجود است.</p>
 *
 * <p>فیلدهای مدیریتی به‌ارث‌رسیده از {@code BaseEntity} در
 * درخواست‌های ورودی قابل تغییر نیستند. در خروجی نیز فقط
 * شناسه و وضعیت حذف منطقی موجودیت نگاشت می‌شوند.</p>
 *
 * @author siyavash-afeilyzadeh
 * @since 1.0.0
 * @see Holiday
 * @see HolidayRequest
 * @see HolidayPatchRequest
 * @see HolidayResponse
 * @see BaseMapper
 */
@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.ERROR,
        unmappedSourcePolicy = ReportingPolicy.ERROR
)
public interface HolidayMapper extends BaseMapper<
        Holiday,
        HolidayRequest,
        HolidayResponse> {

    // region DTO to Entity

    @Override
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "lastModifiedAt", ignore = true)
    @Mapping(target = "lastModifiedBy", ignore = true)
    @Mapping(target = "deletedAt", ignore = true)
    @Mapping(target = "deleted", ignore = true)
    @Mapping(target = "version", ignore = true)
    Holiday toEntity(HolidayRequest request);

    // endregion

    // region Entity to DTO

    @Override
    @BeanMapping(ignoreUnmappedSourceProperties = {
            "createdAt",
            "createdBy",
            "lastModifiedAt",
            "lastModifiedBy",
            "deletedAt",
            "version"
    })
    @Mapping(target = "isDeleted", source = "deleted")
    HolidayResponse toDto(Holiday holiday);

    // endregion

    // region RequestPatch

    @BeanMapping(
            nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
    )
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "lastModifiedAt", ignore = true)
    @Mapping(target = "lastModifiedBy", ignore = true)
    @Mapping(target = "deletedAt", ignore = true)
    @Mapping(target = "deleted", ignore = true)
    @Mapping(target = "version", ignore = true)
    void updateEntity(
            HolidayPatchRequest patchRequest,
            @MappingTarget Holiday holiday
    );

    // endregion

    // region DTO List to Entity List

    @Override
    List<Holiday> toEntityList(List<HolidayRequest> requestList);

    // endregion

    // region Entity List to DTO List

    @Override
    List<HolidayResponse> toResponseList(List<Holiday> entityList);

    // endregion
}
