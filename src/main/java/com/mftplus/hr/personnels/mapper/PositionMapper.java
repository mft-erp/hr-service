
package com.mftplus.hr.personnels.mapper;

import com.mftplus.hr.core.mapper.BaseMapper;
import com.mftplus.hr.personnels.dto.request.PositionRequest;
import com.mftplus.hr.personnels.dto.response.PositionResponse;
import com.mftplus.hr.personnels.model.Position;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.ERROR,
        unmappedSourcePolicy = ReportingPolicy.ERROR
)
public interface PositionMapper
        extends BaseMapper<Position, PositionRequest, PositionResponse> {

    @Override
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "lastModifiedAt", ignore = true)
    @Mapping(target = "lastModifiedBy", ignore = true)
    @Mapping(target = "deletedAt", ignore = true)
    @Mapping(target = "isDeleted", ignore = true)
    @Mapping(target = "version", ignore = true)
    @Mapping(target = "employees", ignore = true)
    Position toEntity(PositionRequest request);

    @Override
    @BeanMapping(
            ignoreUnmappedSourceProperties = {
                    "deletedAt",
                    "employees"
            }
    )
    @Mapping(target = "isDeleted", source = "deleted")
    PositionResponse toDto(Position entity);
}
