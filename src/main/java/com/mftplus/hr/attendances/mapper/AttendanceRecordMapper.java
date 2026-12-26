package com.mftplus.hr.attendances.mapper;

import com.mftplus.hr.attendances.dto.request.AttendanceRecordPatchRequest;
import com.mftplus.hr.attendances.dto.request.AttendanceRecordRequest;
import com.mftplus.hr.attendances.dto.response.AttendanceRecordResponse;
import com.mftplus.hr.attendances.model.AttendanceRecord;
import com.mftplus.hr.core.mapper.BaseMapper;
import org.mapstruct.*;

import java.util.List;

/**
 * نگاشت بین موجودیت {@link AttendanceRecord} و DTOهای مربوط به آن.
 *
 * <p>این Mapper مسئول تبدیل درخواست‌های ورودی به موجودیت گزارش عملکرد،
 * تبدیل موجودیت گزارش عملکرد به پاسخ API و اعمال تغییرات جزئی روی
 * موجودیت موجود است.</p>
 *
 * <p>فیلدهای مدیریتی به‌ارث‌رسیده از {@code BaseEntity} در
 * درخواست‌های ورودی قابل تغییر نیستند. شناسه تخصیص شیفت نیز
 * برای تبدیل به موجودیت مرتبط در لایه Service پردازش می‌شود.</p>
 *
 * @author siyavash-afeilyzadeh
 * @since 1.0.0
 * @see AttendanceRecord
 * @see AttendanceRecordRequest
 * @see AttendanceRecordPatchRequest
 * @see AttendanceRecordResponse
 * @see BaseMapper
 */
@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.ERROR,
        unmappedSourcePolicy = ReportingPolicy.ERROR
)
public interface AttendanceRecordMapper extends BaseMapper<
        AttendanceRecord,
        AttendanceRecordRequest,
        AttendanceRecordResponse> {

    // region DTO to Entity

    @Override
    @BeanMapping(ignoreUnmappedSourceProperties = "shiftAssignmentId")
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "lastModifiedAt", ignore = true)
    @Mapping(target = "lastModifiedBy", ignore = true)
    @Mapping(target = "deletedAt", ignore = true)
    @Mapping(target = "deleted", ignore = true)
    @Mapping(target = "version", ignore = true)
    @Mapping(target = "shiftAssignment", ignore = true)
    AttendanceRecord toEntity(AttendanceRecordRequest request);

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
    @Mapping(target = "shiftAssignmentId", source = "shiftAssignment.id")
    AttendanceRecordResponse toDto(AttendanceRecord attendanceRecord);

    // endregion

    // region RequestPatch

    @BeanMapping(
            nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE,
            ignoreUnmappedSourceProperties = "shiftAssignmentId"
    )
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "lastModifiedAt", ignore = true)
    @Mapping(target = "lastModifiedBy", ignore = true)
    @Mapping(target = "deletedAt", ignore = true)
    @Mapping(target = "deleted", ignore = true)
    @Mapping(target = "version", ignore = true)
    @Mapping(target = "shiftAssignment", ignore = true)
    void updateEntity(
            AttendanceRecordPatchRequest patchRequest,
            @MappingTarget AttendanceRecord attendanceRecord
    );

    // endregion

    // region DTO List to Entity List

    @Override
    List<AttendanceRecord> toEntityList(List<AttendanceRecordRequest> requestList);

    // endregion

    // region Entity List to DTO List

    @Override
    List<AttendanceRecordResponse> toResponseList(List<AttendanceRecord> entityList);

    // endregion
}