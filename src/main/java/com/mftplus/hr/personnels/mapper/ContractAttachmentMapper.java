
package com.mftplus.hr.personnels.mapper;

import com.mftplus.hr.core.mapper.BaseMapper;
import com.mftplus.hr.personnels.dto.request.ContractAttachmentRequest;
import com.mftplus.hr.personnels.dto.response.ContractAttachmentResponse;
import com.mftplus.hr.personnels.model.ContractAttachment;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.ERROR,
        unmappedSourcePolicy = ReportingPolicy.ERROR
)
public interface ContractAttachmentMapper
        extends BaseMapper<ContractAttachment, ContractAttachmentRequest, ContractAttachmentResponse> {

    @Override
    @BeanMapping(
            ignoreUnmappedSourceProperties = {
                    "employmentContractId"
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
    @Mapping(target = "employmentContract", ignore = true)
    ContractAttachment toEntity(ContractAttachmentRequest request);

    @Override
    @BeanMapping(
            ignoreUnmappedSourceProperties = {
                    "deletedAt"
            }
    )
    @Mapping(target = "isDeleted", source = "deleted")
    @Mapping(target = "employmentContractId", source = "employmentContract.id")
    ContractAttachmentResponse toDto(ContractAttachment entity);
}
