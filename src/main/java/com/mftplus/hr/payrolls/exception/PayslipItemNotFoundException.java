package com.mftplus.hr.payrolls.exception;

/**
 * خطای مرتبط با پیدا نشدن ردیف آیتم فیش حقوقی
 */
public class PayslipItemNotFoundException extends RuntimeException{
    public PayslipItemNotFoundException(String message) {
        super(message);
    }

    public PayslipItemNotFoundException(Long id) {
        super("PayslipItem not found with id " + id);
    }
}
