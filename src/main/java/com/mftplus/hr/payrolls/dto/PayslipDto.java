package com.mftplus.hr.payrolls.dto;

import com.mftplus.hr.payrolls.model.PayrollPeriod;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public record PayslipDto (
         BigDecimal baseSalary,

         BigDecimal workedHours,

         BigDecimal overTimeHours,

         BigDecimal underTimeHours,

         BigDecimal grossSalary,

         BigDecimal totalDeductions,

         BigDecimal netSalary,

         BigDecimal status,

         UUID employeeId,

         UUID employeeContractId,

         List<PayrollPeriod> payrollPeriod
){}
