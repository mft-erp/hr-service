package com.mftplus.hr.personnels.service;

import com.mftplus.hr.personnels.enums.ContractStatus;
import com.mftplus.hr.personnels.model.EmploymentContract;
import com.mftplus.hr.personnels.repository.EmploymentContractRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

/**
 * این کلاس منطق مربوط به مدیریت قراردادهای استخدامی را انجام می‌دهد.
 * امکان دریافت، جست‌وجو و فیلتر قراردادها بر اساس شماره قرارداد،
 * کارمند و وضعیت قرارداد را فراهم می‌کند.
 */
@Service
@Transactional
public class EmploymentContractService {

    private final EmploymentContractRepository contractRepository;
    public EmploymentContractService(
            EmploymentContractRepository contractRepository) {
        this.contractRepository = contractRepository;
    }

    /**
     * تمام قراردادها را دریافت می‌کند.
     */
    @Transactional(readOnly = true)
    public List<EmploymentContract> findAll() {
        return contractRepository.findAll();
    }

    /**
     * قرارداد را با شناسه پیدا می‌کند.
     */
    @Transactional(readOnly = true)
    public EmploymentContract findById(UUID id) {
        return contractRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Contract not found: " + id
                        ));
    }

    /**
     * قرارداد را با شماره قرارداد پیدا می‌کند.
     */
    @Transactional(readOnly = true)
    public EmploymentContract findByContractNumber(
            String contractNumber) {

        return contractRepository.findByContractNumber(contractNumber)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Contract not found: " + contractNumber
                        ));
    }

    /**
     * تمام قراردادهای متعلق به یک کارمند را دریافت می‌کند.
     */
    @Transactional(readOnly = true)
    public List<EmploymentContract> findByEmployeeId(UUID employeeId) {
        return contractRepository.findAllByEmployeeId(employeeId);
    }

    /**
     * قراردادها را بر اساس وضعیت آن‌ها فیلتر می‌کند.
     */
    @Transactional(readOnly = true)
    public List<EmploymentContract> findByStatus(ContractStatus status) {
        return contractRepository.findAllByStatus(status);
    }

    /**
     * قرارداد را ذخیره می‌کند؛ ابتدا تکراری نبودن شماره قرارداد بررسی می‌شود.
     */
    public EmploymentContract save(EmploymentContract contract) {

        // بررسی می‌کند آیا شماره قرارداد قبلاً ثبت شده است.
        if (contractRepository.existsByContractNumber(
                contract.getContractNumber())) {

            // اگر شماره قرارداد تکراری باشد، ذخیره انجام نمی‌شود.
            throw new IllegalArgumentException(
                    "Contract number already exists: "
                            + contract.getContractNumber()
            );
        }

        // اگر شماره قرارداد تکراری نباشد، قرارداد ذخیره می‌شود.
        return contractRepository.save(contract);
    }
}