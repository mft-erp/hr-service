package com.mftplus.hr.payrolls.repository;

import com.mftplus.hr.payrolls.enums.PayslipStatus;
import com.mftplus.hr.payrolls.model.Payslip;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface PayslipRepository extends JpaRepository<Payslip, UUID> {

    // جست‌وجوی فیش‌های حقوقی یک کارمند
    List<Payslip> findByEmployeeId (UUID employeeId);

    // جست‌وجوی فیش‌های یک دوره حقوقی (فیش حقوقی یک دوره)
    List<Payslip> findByPayrollPeriodId (UUID payrollPeriodId);

    // جست‌وجوی فیش یک کارمند در یک دوره مشخص
    Optional<Payslip> findByEmployeeIdAndPayrollPeriodId (
            UUID employeeId,
            UUID payrollPeriodId
    );

    // بررسی وجود فیش برای کارمند در یک دوره
    boolean existsByPayrollPeriodAndEmployeeId(
            UUID payrollPeriodId,
            UUID employeeId
    );

    boolean existsByPayrollPeriodIdAndEmployeeIdNot (
            UUID payrollPeriodId,
            UUID employeeId,
            UUID id
    );

    // فیش حقوقی یک کارمند در یک بازه زمانی
    List<Payslip> findByEmployeeIdAndPayrollPeriod_EndDateGreaterThanEqualAndPayrollPeriod_StartDateLessThanEqual(
            UUID employeeId,
            LocalDate startDate,
            LocalDate endDate
    );

    // فیش حقوقی چند کارمند در یک بازه زمانی
    List<Payslip> findByEmployeeIdInAndPayrollPeriod_EndDateGreaterThanEqualAndPayrollPeriod_StartDateLessThanEqual(
            Collection<UUID> employeeIds,
            LocalDate startDate,
            LocalDate endDate
    );

    // فیش حقوقی همه کارمندان در یک بازه زمانی
    List<Payslip> findByPayrollPeriod_EndDateGreaterThanEqualAndPayrollPeriod_StartDateLessThanEqual(
            LocalDate startDate,
            LocalDate endDate
    );

    List<Payslip> findByEmployeeIdOrderByCreatedAtDesc(UUID employeeId);

    List<Payslip> findByStatus(PayslipStatus status);

    // جست‌وجوی فیش حقوقی بر اساس شناسه
    Optional<Payslip> findById(UUID id);

//    List<Payslip> id(UUID id);
//
//    List<Payslip> id();
}
