package com.mftplus.hr.payrolls.dto;

import com.mftplus.hr.payrolls.enums.PayslipStatus;
import com.mftplus.hr.payrolls.enums.SalaryItemCategory;

public record SalaryItemType(

        String code,

        String name,

        boolean isActive,

        PayslipStatus status,

        SalaryItemCategory category

) {
}
