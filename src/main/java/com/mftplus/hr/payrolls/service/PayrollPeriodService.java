package com.mftplus.hr.payrolls.service;

import com.mftplus.hr.payrolls.dto.response.PayrollPeriodResponse;
import com.mftplus.hr.payrolls.exception.PayrollNotFoundException;
import com.mftplus.hr.payrolls.model.PayrollPeriod;
import com.mftplus.hr.payrolls.repository.PayrollPeriodRepository;
import com.mftplus.hr.payrolls.repository.PayslipRepository;
import jakarta.validation.constraints.NotNull;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

/**
 * این سرویس مدیریت حقوق و دستمزد را برعهده دارد
 */

@Service
@Transactional
public class PayrollPeriodService {

    private final PayrollPeriodRepository payrollPeriodRepository;
    private final PayslipRepository payslipRepository;

    public PayrollPeriodService(PayrollPeriodRepository payrollPeriodRepository, PayslipRepository payslipRepository) {
        this.payrollPeriodRepository = payrollPeriodRepository;
        this.payslipRepository = payslipRepository;
    }


    public void save(PayrollPeriod payrollPeriod) {
        payrollPeriodRepository.save(payrollPeriod);
    }

    public void update(PayrollPeriod payrollPeriod) {
        payrollPeriodRepository.save(payrollPeriod);
    }

    public void deletedById(UUID id) {
        payrollPeriodRepository.deleteById(id);
    }

    //todo:اضافه کردن findAl که براساس زمان مرتب کنه به ترتیب
    //دریافت لیست تمام دوره های حقوقی
//    @Transactional(readOnly = true)
//    public List<PayrollPeriod> findAll() {
//        return payrollPeriodRepository.findAll();
//    }

    public List<PayrollPeriodResponse> findAll(){
        return payrollPeriodRepository.findAllByOrderByStartDateDesc();
    }

    //جست و جوی دوره حقوقی براساس شناسه
    @Transactional(readOnly = true)
    public PayrollPeriod findById(UUID id) throws PayrollNotFoundException {
        return payrollPeriodRepository.findById(id).orElseThrow(() -> new PayrollNotFoundException("دوره حقوقی یافت نشد"));
    }

    // ایجاد دوره جدید
    @Transactional
    public PayrollPeriod create(PayrollPeriod payrollPeriod) {
        validateDateRange(payrollPeriod);
        if (payrollPeriod.getStatus() == null){
//            payrollPeriod.setStatus(payrollPeriod.OPEN);  // todo: OPEN که داخل enum هست ولی اینجا نمیشه استفاده کرد
        }
        return payrollPeriodRepository.save(payrollPeriod);
    }

    // ساخت یه مدل برای فرم
    @Transactional(readOnly = true)
    public PayrollPeriod findForForm(UUID id) throws PayrollNotFoundException {
        PayrollPeriod p = findById(id);
        return PayrollPeriod.builder().title(p.getTitle()).startDate(p.getStartDate()).endDate(p.getEndDate()).build();
    }

    //ویرایش دوره حقوقی موجود
    @Transactional
    public PayrollPeriod update(UUID id, PayrollPeriod updatePayrollPeriod) throws PayrollNotFoundException {
        PayrollPeriod existing = findById(id);
        existing.setTitle(updatePayrollPeriod.getTitle());
        existing.setStartDate(updatePayrollPeriod.getStartDate());
        existing.setEndDate(updatePayrollPeriod.getEndDate());
        existing.setStatus(updatePayrollPeriod.getStatus());
        return payrollPeriodRepository.save(existing);
    }


    public void validateDateRange(PayrollPeriod period) {
        if (period.getStartDate() != null && period.getEndDate() != null && period.getEndDate().isBefore(period.getStartDate())) {
            throw  new IllegalArgumentException("تاریخ پایان دوره نمی توتند قبل از شروع دوره باشد");
        }
    }


    public List<PayrollPeriodResponse> findAll(int page, int size) {
        return payrollPeriodRepository.findAllByOrderByStartDateDesc(page, size);
    }

}
