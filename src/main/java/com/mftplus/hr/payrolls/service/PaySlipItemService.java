package com.mftplus.hr.payrolls.service;

import com.mftplus.hr.payrolls.exception.PayrollResourceNotFoundException;
import com.mftplus.hr.payrolls.model.PayrollPeriod;
import com.mftplus.hr.payrolls.model.PayslipItem;
import com.mftplus.hr.payrolls.repository.PayrollPeriodRepository;
import com.mftplus.hr.payrolls.repository.PayslipItemRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

/**
 * سرویس مدیریت ردیف های فیش حقوقی
 */

@Service
@Transactional
public class PaySlipItemService {
    private final PayslipItemRepository payslipItemRepository;

    public PaySlipItemService(PayslipItemRepository payslipItemRepository) {
        this.payslipItemRepository = payslipItemRepository;
    }

    public void save(PayslipItem payslipItem) {
        payslipItemRepository.save(payslipItem);
    }
    public void update (PayslipItem payslipItem) {
        payslipItemRepository.save(payslipItem);
    }
    public void deletedById (UUID id) {
        payslipItemRepository.deleteById(id);
    }

    //پیدا کردن تمام اقلام یک فیش حقوقی
    @Transactional(readOnly = true)
    public List<PayslipItem> findByPaySlipId(UUID paySlipId) {
        return payslipItemRepository.findByPayslipId(paySlipId);
    }

    @Transactional(readOnly = true)
    public PayslipItem findById(UUID id) throws PayrollResourceNotFoundException {
        return payslipItemRepository.findById(id).orElseThrow(()->new PayrollResourceNotFoundException(""));
    }





}
