package com.mftplus.hr.payrolls.exception;

/**
 * خطای مرتبط با پیدا نشدن دوره حقوق و دستمزد
 */
public class PayrollPeriodNotFoundException  extends RuntimeException{
     public PayrollPeriodNotFoundException(String message) {
         super(message);
     }

     public PayrollPeriodNotFoundException(Long id) {
         super("PayrollPeriod not found with id " + id);
     }


}
