package com.mftplus.hr.payrolls.dto;

import com.mftplus.hr.payrolls.enums.PayslipStatus;
import com.mftplus.hr.payrolls.enums.SalaryItemCategory;
import com.mftplus.hr.payrolls.model.Payslip;

import java.math.BigDecimal;

public record PayslipItem(

        String name,

        BigDecimal amount,

        String description,

        PayslipStatus status,

        SalaryItemCategory category,

        Payslip payslip

) {
}
