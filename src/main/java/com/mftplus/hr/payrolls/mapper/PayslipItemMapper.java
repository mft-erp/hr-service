package com.mftplus.hr.payrolls.mapper;

import com.mftplus.hr.core.mapper.BaseMapper;
import com.mftplus.hr.payrolls.dto.request.PayslipItemRequest;
import com.mftplus.hr.payrolls.dto.response.PayslipItemResponse;
import com.mftplus.hr.payrolls.model.PayslipItem;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.ERROR,
        unmappedSourcePolicy = ReportingPolicy.ERROR
)
public interface PayslipItemMapper extends BaseMapper<PayslipItem , PayslipItemRequest , PayslipItemResponse> {


}
