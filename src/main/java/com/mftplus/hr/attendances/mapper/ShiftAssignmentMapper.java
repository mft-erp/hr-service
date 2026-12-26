package com.mftplus.hr.attendances.mapper;

import com.mftplus.hr.attendances.dto.request.ShiftAssignmentPatchRequest;
import com.mftplus.hr.attendances.dto.request.ShiftAssignmentRequest;
import com.mftplus.hr.attendances.dto.response.ShiftAssignmentResponse;
import com.mftplus.hr.attendances.model.ShiftAssignment;
import com.mftplus.hr.core.mapper.BaseMapper;
import org.mapstruct.*;

import java.util.List;

/**
 * نگاشت بین موجودیت {@link ShiftAssignment} و DTOهای مربوط به آن.
 *
 * <p>این Mapper مسئول تبدیل درخواست‌های ورودی به موجودیت تخصیص شیفت،
 * تبدیل موجودیت تخصیص شیفت به پاسخ API و اعمال تغییرات جزئی روی
 * موجودیت موجود است.</p>
 *
 * <p>فیلدهای مدیریتی به‌ارث‌رسیده از {@code BaseEntity} در
 * درخواست‌های ورودی قابل تغییر نیستند. شناسه‌های مربوط به روابط
 * نیز برای تبدیل به موجودیت‌های مرتبط در لایه Service پردازش می‌شوند.</p>
 *
 * @author siyavash-afeilyzadeh
 * @since 1.0.0
 * @see ShiftAssignment
 * @see ShiftAssignmentRequest
 * @see ShiftAssignmentPatchRequest
 * @see ShiftAssignmentResponse
 * @see BaseMapper
 */
@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.ERROR,
        unmappedSourcePolicy = ReportingPolicy.ERROR
)
public interface ShiftAssignmentMapper extends BaseMapper<
        ShiftAssignment,
        ShiftAssignmentRequest,
        ShiftAssignmentResponse> {

    // region DTO to Entity

    @Override
    @BeanMapping(ignoreUnmappedSourceProperties = {
            "shiftId",
            "attendanceRecordId"
    })
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "lastModifiedAt", ignore = true)
    @Mapping(target = "lastModifiedBy", ignore = true)
    @Mapping(target = "deletedAt", ignore = true)
    @Mapping(target = "deleted", ignore = true)
    @Mapping(target = "version", ignore = true)
    @Mapping(target = "shift", ignore = true)
    @Mapping(target = "attendanceRecord", ignore = true)
    ShiftAssignment toEntity(ShiftAssignmentRequest request);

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
    ShiftAssignmentResponse toDto(ShiftAssignment shiftAssignment);

    // endregion

    // region RequestPatch

    @BeanMapping(
            nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE,
            ignoreUnmappedSourceProperties = {
                    "shiftId",
                    "attendanceRecordId"
            }
    )
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "lastModifiedAt", ignore = true)
    @Mapping(target = "lastModifiedBy", ignore = true)
    @Mapping(target = "deletedAt", ignore = true)
    @Mapping(target = "deleted", ignore = true)
    @Mapping(target = "version", ignore = true)
    @Mapping(target = "shift", ignore = true)
    @Mapping(target = "attendanceRecord", ignore = true)
    void updateEntity(
            ShiftAssignmentPatchRequest patchRequest,
            @MappingTarget ShiftAssignment shiftAssignment
    );

    // endregion

    // region DTO List to Entity List

    @Override
    List<ShiftAssignment> toEntityList(List<ShiftAssignmentRequest> requestList);

    // endregion

    // region Entity List to DTO List

    @Override
    List<ShiftAssignmentResponse> toResponseList(List<ShiftAssignment> shiftAssignmentList);

    // endregion
}
