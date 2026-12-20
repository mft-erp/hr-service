package com.mftplus.hr.payrolls.exception;

/**
 * خطای مرتبط با پیدا نشدن نوع آیتم حقوقی
 */
public class SalaryItemTypeNotFoundException extends RuntimeException{
    public SalaryItemTypeNotFoundException(String message) {
        super(message);
    }

    public SalaryItemTypeNotFoundException(Long id) {
        super("Salary Item Type Not Found with ID: " + id);
    }
}
