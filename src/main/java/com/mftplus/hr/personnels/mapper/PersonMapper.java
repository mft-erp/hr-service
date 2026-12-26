
package com.mftplus.hr.personnels.mapper;

import com.mftplus.hr.core.mapper.BaseMapper;
import com.mftplus.hr.personnels.dto.request.PersonRequest;
import com.mftplus.hr.personnels.dto.response.PersonResponse;
import com.mftplus.hr.personnels.model.Person;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.ERROR,
        unmappedSourcePolicy = ReportingPolicy.ERROR
)
public interface PersonMapper
        extends BaseMapper<Person, PersonRequest, PersonResponse> {

    @Override
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "lastModifiedAt", ignore = true)
    @Mapping(target = "lastModifiedBy", ignore = true)
    @Mapping(target = "deletedAt", ignore = true)
    @Mapping(target = "isDeleted", ignore = true)
    @Mapping(target = "version", ignore = true)
    @Mapping(target = "employee", ignore = true)
    Person toEntity(PersonRequest request);

    @Override
    @BeanMapping(
            ignoreUnmappedSourceProperties = {"deletedAt", "employee"}
    )
    @Mapping(target = "isDeleted", source = "deleted")
    PersonResponse toDto(Person entity);
}
