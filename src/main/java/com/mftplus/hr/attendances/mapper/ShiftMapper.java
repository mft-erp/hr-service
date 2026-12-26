package com.mftplus.hr.attendances.mapper;

import com.mftplus.hr.attendances.dto.request.ShiftPatchRequest;
import com.mftplus.hr.attendances.dto.request.ShiftRequest;
import com.mftplus.hr.attendances.dto.response.ShiftResponse;
import com.mftplus.hr.attendances.model.Shift;
import com.mftplus.hr.core.mapper.BaseMapper;
import org.mapstruct.*;

import java.util.List;

/**
 * نگاشت بین موجودیت {@link Shift} و DTOهای مربوط به آن.
 *
 * <p>این Mapper مسئول تبدیل درخواست‌های ورودی به موجودیت شیفت،
 * تبدیل موجودیت شیفت به پاسخ API و اعمال تغییرات جزئی روی
 * موجودیت موجود است.</p>
 *
 * <p>فیلدهای مدیریتی به‌ارث‌رسیده از {@code BaseEntity} در
 * درخواست‌های ورودی قابل تغییر نیستند. در خروجی نیز فقط
 * شناسه و وضعیت حذف منطقی موجودیت نگاشت می‌شوند.</p>
 *
 * @author siyavash-afeilyzadeh
 * @since 1.0.0
 * @see Shift
 * @see ShiftRequest
 * @see ShiftPatchRequest
 * @see ShiftResponse
 * @see BaseMapper
 */
@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.ERROR,
        unmappedSourcePolicy = ReportingPolicy.ERROR
)
public interface ShiftMapper extends BaseMapper<
        Shift,
        ShiftRequest,
        ShiftResponse
        > {

    // region DTO to Entity

    @Override
    @BeanMapping(ignoreUnmappedSourceProperties = "assignmentIds")
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "lastModifiedAt", ignore = true)
    @Mapping(target = "lastModifiedBy", ignore = true)
    @Mapping(target = "deletedAt", ignore = true)
    @Mapping(target = "deleted", ignore = true)
    @Mapping(target = "version", ignore = true)
    @Mapping(target = "assignments", ignore = true)
    Shift toEntity(ShiftRequest request);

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
    ShiftResponse toDto(Shift shift);

    // endregion

    // region RequestPatch

    @BeanMapping(
            nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE,
            ignoreUnmappedSourceProperties = "assignmentIds"
    )
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "lastModifiedAt", ignore = true)
    @Mapping(target = "lastModifiedBy", ignore = true)
    @Mapping(target = "deletedAt", ignore = true)
    @Mapping(target = "deleted", ignore = true)
    @Mapping(target = "version", ignore = true)
    @Mapping(target = "assignments", ignore = true)
    void updateEntity(
            ShiftPatchRequest patchRequest,
            @MappingTarget Shift shift
    );

    // endregion

    // region DTO List to Entity List

    @Override
    List<Shift> toEntityList(List<ShiftRequest> requestList);

    // endregion

    // region Entity List to DTO List

    @Override
    List<ShiftResponse> toResponseList(List<Shift> entityList);

    // endregion
}