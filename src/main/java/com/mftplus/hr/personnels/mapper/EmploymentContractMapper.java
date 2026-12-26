
package com.mftplus.hr.personnels.mapper;

import com.mftplus.hr.core.mapper.BaseMapper;
import com.mftplus.hr.personnels.dto.request.EmploymentContractRequest;
import com.mftplus.hr.personnels.dto.response.EmploymentContractResponse;
import com.mftplus.hr.personnels.model.EmploymentContract;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.ERROR,
        unmappedSourcePolicy = ReportingPolicy.ERROR
)
public interface EmploymentContractMapper
        extends BaseMapper<EmploymentContract, EmploymentContractRequest, EmploymentContractResponse> {

    @Override
    @BeanMapping(
            ignoreUnmappedSourceProperties = {
                    "employeeId"
            }
    )
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "lastModifiedAt", ignore = true)
    @Mapping(target = "lastModifiedBy", ignore = true)
    @Mapping(target = "deletedAt", ignore = true)
    @Mapping(target = "isDeleted", ignore = true)
    @Mapping(target = "version", ignore = true)
    @Mapping(target = "employee", ignore = true)
    @Mapping(target = "attachments", ignore = true)
    EmploymentContract toEntity(EmploymentContractRequest request);

    @Override
    @BeanMapping(
            ignoreUnmappedSourceProperties = {
                    "deletedAt",
                    "attachments"
            }
    )
    @Mapping(target = "isDeleted", source = "deleted")
    @Mapping(target = "employeeId", source = "employee.id")
    EmploymentContractResponse toDto(EmploymentContract entity);
}
