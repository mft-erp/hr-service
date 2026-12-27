package com.mftplus.hr.payrolls.mapper;

import com.mftplus.hr.core.mapper.BaseMapper;
import com.mftplus.hr.payrolls.dto.request.PayslipRequest;
import com.mftplus.hr.payrolls.dto.response.PayslipResponse;
import com.mftplus.hr.payrolls.model.Payslip;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.ERROR,
        unmappedSourcePolicy = ReportingPolicy.ERROR
)
public interface PayslipMapper extends BaseMapper<Payslip , PayslipRequest , PayslipResponse> {

}
