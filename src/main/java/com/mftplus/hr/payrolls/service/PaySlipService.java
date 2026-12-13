package com.mftplus.hr.payrolls.service;

import com.mftplus.hr.payrolls.enums.PayslipStatus;
import com.mftplus.hr.payrolls.exception.PayrollNotFoundException;
import com.mftplus.hr.payrolls.exception.PayrollResourceNotFoundException;
import com.mftplus.hr.payrolls.model.PayrollPeriod;
import com.mftplus.hr.payrolls.model.Payslip;
import com.mftplus.hr.payrolls.repository.PayslipRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.UUID;

/**
 * سرویس صدور و محاسبه و مدیریت فیش های حقوقی پرسنل
 */

@Service
@Transactional
public class PaySlipService {
    private final PayslipRepository payslipRepository;
    private final PayrollPeriodService payrollPeriodService;

    //ساعت کار موظفی استاندارد ماهانه (176 ساعت)
    private final static BigDecimal STANDARD_MONTHLY_HOURS_WORK = new BigDecimal("176.00");

    //ضریب محاسبه اضافه کاری (1.4 برایر نرخ عادی)
    private final static BigDecimal OVERTIME_FACTOR = new BigDecimal("1.40");

    // نرخ بیمه سهم هر کارمند (7 درصد)
    private final static BigDecimal INSURANCE_RATE = new BigDecimal("0.07");


    public PaySlipService(PayslipRepository payslipRepository, PayrollPeriodService payrollPeriodService) {
        this.payslipRepository = payslipRepository;
        this.payrollPeriodService = payrollPeriodService;
    }

    public void save(Payslip payslip) {
        payslipRepository.save(payslip);
    }

    public void update(Payslip payslip) {
        payslipRepository.save(payslip);
    }

    public void delete(Payslip payslip) {
        payslipRepository.delete(payslip);
    }

    @Transactional(readOnly = true)
    public List<Payslip> findAll() {
        return payslipRepository.findAll();
    }

    //جست و جوی فیش یک دوره حقیقی
    @Transactional(readOnly = true)
    public List<Payslip> findByPeriodId(UUID periodId) {
        return payslipRepository.findByPayrollPeriodId(periodId);
    }

    @Transactional(readOnly = true)
    public Payslip findById(UUID id) throws PayrollResourceNotFoundException {
        return payslipRepository.findById(id).orElseThrow(() -> new PayrollResourceNotFoundException("فیش حقوقی یافت نشد"));
    }

    /**
     * صدور و محاسبه خودکار فیش حقوقی براساس کارکرد و حقوق پایه
     */

    @Transactional
    public Payslip createAndCalculate(Payslip payslip, UUID payrollPeriodId) throws PayrollNotFoundException {
        PayrollPeriod period = payrollPeriodService.findById(payrollPeriodId);

        if (payslipRepository.existsByPayrollPeriodAndEmployeeId(payrollPeriodId, payslip.getEmployeeId())) {
            throw new IllegalArgumentException(
                    "Payslip already exists for employeeId="
                            + payslip.getEmployeeId()
                            + "in periodId="
                            + payrollPeriodId
            );
        }

        payslip.setPayrollPeriod(period);
        applySalaryCalculations(payslip);
        payslip.setStatus(PayslipStatus.CALCULATED);
        return payslipRepository.save(payslip);
    }


    /**
     * ویرایش و محاسبه مجدد فیش حقوقی موجود
     * نکته این هست که فیش که پرداخت شده دیگر قابل ویرایش نیست
     */

    @Transactional
    public Payslip updateAndRecalculate(UUID id, Payslip updatePayslip, UUID payrollPeriodId) throws PayrollResourceNotFoundException, PayrollNotFoundException {
        Payslip existing = findById(id);
        if (existing.getStatus() == PayslipStatus.PAID) {
            throw new IllegalStateException("فیش حقوقی پرداخت شده قایل ویرایش نمی باشد");
        }
        PayrollPeriod period = payrollPeriodService.findById(payrollPeriodId);
        if (payslipRepository.existsByPayrollPeriodIdAndEmployeeIdNot(payrollPeriodId, updatePayslip.getEmployeeId(), id)) {
            throw new IllegalArgumentException(
                    "Payslip already exists for employeeId=" +
                            updatePayslip.getEmployeeId()
                            + "in periodId=" + payrollPeriodId
            );
        }
        existing.setPayrollPeriod(period);
        existing.setEmployeeId(updatePayslip.getEmployeeId());
        existing.setBaseSalary(updatePayslip.getBaseSalary());
        existing.setWorkedHours(updatePayslip.getWorkedHours());
        existing.setOverTimeHours(updatePayslip.getOverTimeHours());
        existing.setUnderTimeHours(updatePayslip.getUnderTimeHours());
        existing.setStatus(PayslipStatus.CALCULATED);

        applySalaryCalculations(existing);
        return payslipRepository.save(existing);
    }

    /**
     * محاسبه مزایا و کسورات و خالص پرداختی
     */

    private void applySalaryCalculations(Payslip payslip) {
        //todo:
        // محاسبه نرخ دستمزد هر ساعتکار عادی براساس176 ساعت موظفی
        BigDecimal hourlyRate = payslip.getBaseSalary()
                .divide(STANDARD_MONTHLY_HOURS_WORK , 2 , RoundingMode.HALF_UP);


        //محاسبه مبلغ اضافه کاری
        BigDecimal overtimePay = hourlyRate
                .multiply(OVERTIME_FACTOR)
                .multiply(payslip.getOverTimeHours())
                .setScale(2,RoundingMode.HALF_UP);


        // جمع کل مزایا و پرداختی ها (حقوق پایه + اضافه کاری)
        BigDecimal SumOfTheEarnings = payslip.getBaseSalary()
                .add(overtimePay)
                .setScale(2 , RoundingMode.HALF_UP);


        //محاسبه جریمه کسر کار
        BigDecimal underTimeDeduction = hourlyRate
                .multiply(payslip.getUnderTimeHours())
                .setScale(2, RoundingMode.HALF_UP);


        //محاسبه بیمه سهم کارمند (7 درصد حقوق پایه )
        BigDecimal insuranceDeduction = payslip.getBaseSalary()
                .multiply(INSURANCE_RATE)
                .setScale(2, RoundingMode.HALF_UP);


        //جمع تمامی کسورات
        BigDecimal totalDeduction = underTimeDeduction
                .add(insuranceDeduction)
                .setScale(2, RoundingMode.HALF_UP);

        //محاسبه خالص پرداختی
        BigDecimal netSalary = SumOfTheEarnings
                .subtract(totalDeduction)
                .setScale(2, RoundingMode.HALF_UP);
        if (netSalary.compareTo(BigDecimal.ZERO) < 0) {
            netSalary = BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
        }
        payslip.setGrossSalary(SumOfTheEarnings);
        payslip.setTotalDeductions(totalDeduction);
        payslip.setNetSalary(netSalary);
    }

    // تایید نهایی فیش حقوقی (برای فیش های محاسبه شده یا در انتظار تایید)
    @Transactional
    public void approvePayslip(UUID id) throws PayrollResourceNotFoundException {
        Payslip payslip = findById(id);
        if (payslip.getStatus() != PayslipStatus.CALCULATED && payslip.getStatus() != PayslipStatus.PENDING_APPROVAL){
            throw new IllegalStateException("تنها فیش های محاسبه شده یا در انتظار تایید قابل تایید هستند");
        }
        payslip.setStatus(PayslipStatus.APPROVED);
        payslipRepository.save(payslip);
    }




}
