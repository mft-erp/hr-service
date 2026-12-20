package com.mftplus.hr.payrolls.exception;

/**
 * خطای مرتبط با پیدا نشدن فیش حقوقی
 */
public class PayslipNotFoundException extends RuntimeException{
    public PayslipNotFoundException(String message) {
        super(message);
    }

    public PayslipNotFoundException(Long id) {
        super("Payslip id " + id + " not found");
    }
}
