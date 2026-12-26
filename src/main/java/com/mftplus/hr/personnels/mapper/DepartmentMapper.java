
package com.mftplus.hr.personnels.mapper;

import com.mftplus.hr.core.mapper.BaseMapper;
import com.mftplus.hr.personnels.dto.request.DepartmentRequest;
import com.mftplus.hr.personnels.dto.response.DepartmentResponse;
import com.mftplus.hr.personnels.model.Department;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.ERROR,
        unmappedSourcePolicy = ReportingPolicy.ERROR
)
public interface DepartmentMapper
        extends BaseMapper<Department, DepartmentRequest, DepartmentResponse> {

    @Override
    @BeanMapping(
            ignoreUnmappedSourceProperties = {
                    "parentId",
                    "managerId"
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
    @Mapping(target = "parent", ignore = true)
    @Mapping(target = "manager", ignore = true)
    @Mapping(target = "children", ignore = true)
    @Mapping(target = "employees", ignore = true)
    Department toEntity(DepartmentRequest request);

    @Override
    @BeanMapping(
            ignoreUnmappedSourceProperties = {
                    "deletedAt",
                    "children",
                    "employees"
            }
    )
    @Mapping(target = "isDeleted", source = "deleted")
    @Mapping(target = "parentId", source = "parent.id")
    @Mapping(target = "managerId", source = "manager.id")
    DepartmentResponse toDto(Department entity);
}
