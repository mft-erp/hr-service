
package com.mftplus.hr.personnels.mapper;

import com.mftplus.hr.core.mapper.BaseMapper;
import com.mftplus.hr.personnels.dto.request.EmployeeRequest;
import com.mftplus.hr.personnels.dto.response.EmployeeResponse;
import com.mftplus.hr.personnels.model.Employee;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.ERROR,
        unmappedSourcePolicy = ReportingPolicy.ERROR
)
public interface EmployeeMapper
        extends BaseMapper<Employee, EmployeeRequest, EmployeeResponse> {

    @Override
    @BeanMapping(
            ignoreUnmappedSourceProperties = {
                    "personId",
                    "departmentId",
                    "positionId"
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
    @Mapping(target = "person", ignore = true)
    @Mapping(target = "department", ignore = true)
    @Mapping(target = "position", ignore = true)
    @Mapping(target = "managedDepartments", ignore = true)
    @Mapping(target = "contracts", ignore = true)
    Employee toEntity(EmployeeRequest request);

    @Override
    @BeanMapping(
            ignoreUnmappedSourceProperties = {
                    "deletedAt",
                    "person",
                    "department",
                    "position",
                    "managedDepartments",
                    "contracts"
            }
    )
    @Mapping(target = "isDeleted", source = "deleted")
    @Mapping(target = "personId", source = "person.id")
    @Mapping(target = "departmentId", source = "department.id")
    @Mapping(target = "positionId", source = "position.id")
    EmployeeResponse toDto(Employee entity);
}
