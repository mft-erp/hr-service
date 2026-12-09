
package com.mftplus.hr.personnels.repository;

import com.mftplus.hr.personnels.enums.ContractStatus;
import com.mftplus.hr.personnels.model.EmploymentContract;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
/**
 * این اینترفیس برای دسترسی به اطلاعات قراردادهای استخدامی و جست‌وجوی
 * آن‌ها بر اساس شماره قرارداد، کارمند و وضعیت قرارداد است.
 */
public interface EmploymentContractRepository
        extends JpaRepository<EmploymentContract, UUID> {
    //پیدا کردن با شماره قرارداد
    Optional<EmploymentContract> findByContractNumber(
            String contractNumber
    );
    //بررسی تکراری بودن شماره قرارداد
    boolean existsByContractNumber(String contractNumber);
    //قراردادهای یک کارمند
    List<EmploymentContract> findAllByEmployeeId(UUID employeeId);
    //تمام قراردادهای دارای وضعیت مشخص
    List<EmploymentContract> findAllByStatus(ContractStatus status);
}
