package com.mftplus.hr.payrolls.mapper;

import com.mftplus.hr.core.mapper.BaseMapper;
import com.mftplus.hr.payrolls.dto.request.SalaryItemTypeRequest;
import com.mftplus.hr.payrolls.dto.response.SalaryItemTypeResponse;
import com.mftplus.hr.payrolls.model.SalaryItemType;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.ERROR,
        unmappedSourcePolicy = ReportingPolicy.ERROR
)
public interface SalaryItemTypeMapper extends BaseMapper<SalaryItemType, SalaryItemTypeRequest, SalaryItemTypeResponse> {



}
