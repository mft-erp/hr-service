package com.mftplus.hr.payrolls.mapper;

import com.mftplus.hr.core.mapper.BaseMapper;
import com.mftplus.hr.payrolls.dto.request.PayrollPeriodRequest;
import com.mftplus.hr.payrolls.dto.response.PayrollPeriodResponse;
import com.mftplus.hr.payrolls.model.PayrollPeriod;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;


@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.ERROR,
        unmappedSourcePolicy = ReportingPolicy.ERROR
)
public interface PayrollPeriodMapper extends BaseMapper<PayrollPeriod , PayrollPeriodRequest , PayrollPeriodResponse> {




}
