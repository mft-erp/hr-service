package com.mftplus.hr.attendances.mapper;

import com.mftplus.hr.attendances.dto.request.LeaveRequestPatchRequest;
import com.mftplus.hr.attendances.dto.request.LeaveRequestRequest;
import com.mftplus.hr.attendances.dto.response.LeaveRequestResponse;
import com.mftplus.hr.attendances.model.LeaveRequest;
import com.mftplus.hr.core.mapper.BaseMapper;
import org.mapstruct.*;

import java.util.List;

/**
 * نگاشت بین موجودیت {@link LeaveRequest} و DTOهای مربوط به آن.
 *
 * <p>این Mapper مسئول تبدیل درخواست‌های ورودی به موجودیت درخواست مرخصی،
 * تبدیل موجودیت درخواست مرخصی به پاسخ API و اعمال تغییرات جزئی روی
 * موجودیت موجود است.</p>
 *
 * <p>فیلدهای مدیریتی به‌ارث‌رسیده از {@code BaseEntity} در
 * درخواست‌های ورودی قابل تغییر نیستند. شناسه‌های مربوط به روابط
 * نیز برای پردازش در لایه Service مدیریت می‌شوند.</p>
 *
 * @author siyavash-afeilyzadeh
 * @since 1.0.0
 * @see LeaveRequest
 * @see LeaveRequestRequest
 * @see LeaveRequestPatchRequest
 * @see LeaveRequestResponse
 * @see BaseMapper
 */
@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.ERROR,
        unmappedSourcePolicy = ReportingPolicy.ERROR
)
public interface LeaveRequestMapper extends BaseMapper<
        LeaveRequest,
        LeaveRequestRequest,
        LeaveRequestResponse> {

    // region DTO to Entity

    @Override
    @BeanMapping(ignoreUnmappedSourceProperties = {
            "employeeId",
            "approvedByUserId"
    })
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "lastModifiedAt", ignore = true)
    @Mapping(target = "lastModifiedBy", ignore = true)
    @Mapping(target = "deletedAt", ignore = true)
    @Mapping(target = "deleted", ignore = true)
    @Mapping(target = "version", ignore = true)
    @Mapping(target = "employeeId", ignore = true)
    @Mapping(target = "approvedByUserId", ignore = true)
    LeaveRequest toEntity(LeaveRequestRequest request);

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
    LeaveRequestResponse toDto(LeaveRequest leaveRequest);

    // endregion

    // region RequestPatch

    @BeanMapping(
            nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE,
            ignoreUnmappedSourceProperties = {
                    "employeeId",
                    "approvedByUserId"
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
    @Mapping(target = "employeeId", ignore = true)
    @Mapping(target = "approvedByUserId", ignore = true)
    void updateEntity(
            LeaveRequestPatchRequest patchRequest,
            @MappingTarget LeaveRequest leaveRequest
    );

    // endregion

    // region DTO List to Entity List

    @Override
    List<LeaveRequest> toEntityList(List<LeaveRequestRequest> requestList);

    // endregion

    // region Entity List to DTO List

    @Override
    List<LeaveRequestResponse> toResponseList(List<LeaveRequest> entityList);

    // endregion
}