package com.mftplus.hr.personnels.service;

import com.mftplus.hr.personnels.model.EmploymentContract;
import com.mftplus.hr.personnels.repository.EmploymentContractRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

/**
 * سرویس مدیریت قراردادهای استخدامی.
 * عملیات ثبت، ویرایش، حذف و دریافت قراردادها را انجام می‌دهد.
 */
@Service
@Transactional
public class EmploymentContractService {

    private final EmploymentContractRepository repository;

    public EmploymentContractService(
            EmploymentContractRepository repository) {
        this.repository = repository;
    }

    // ثبت یک قرارداد استخدامی
    public EmploymentContract save(EmploymentContract contract) {
        if (repository.existsByContractNumber(contract.getContractNumber())) {
            throw new IllegalArgumentException(
                    "Contract number already exists: "
                            + contract.getContractNumber()
            );
        }
        return repository.save(contract);
    }

    // ثبت چند قرارداد استخدامی
    public List<EmploymentContract> saveAll(
            List<EmploymentContract> contracts) {
        return repository.saveAll(contracts);
    }

    // ویرایش یک قرارداد موجود
    public EmploymentContract update(
            UUID id, EmploymentContract contract) {
        findById(id);
        contract.setId(id);
        return repository.save(contract);
    }

    // ویرایش چند قرارداد موجود
    public List<EmploymentContract> updateAll(
            List<EmploymentContract> contracts) {
        for (EmploymentContract contract : contracts) {
            if (contract.getId() == null) {
                throw new IllegalArgumentException(
                        "Contract ID is required for update"
                );
            }
            findById(contract.getId());
        }
        return repository.saveAll(contracts);
    }

    // حذف یک قرارداد
    public void deleteById(UUID id) {
        findById(id);
        repository.deleteById(id);
    }

    // حذف چند قرارداد
    public void deleteAllById(List<UUID> ids) {
        for (UUID id : ids) {
            findById(id);
        }
        repository.deleteAllById(ids);
    }

    // دریافت همه قراردادها
    @Transactional(readOnly = true)
    public List<EmploymentContract> findAll() {
        return repository.findAll();
    }

    // دریافت قراردادها به‌صورت صفحه‌بندی‌شده
    @Transactional(readOnly = true)
    public List<EmploymentContract> findAll(int page, int size) {
        validatePage(page, size);
        return repository.findAll(PageRequest.of(page, size)).getContent();
    }

    // پیدا کردن قرارداد با شناسه
    @Transactional(readOnly = true)
    public EmploymentContract findById(UUID id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Employment contract not found: " + id
                ));
    }

    // بررسی معتبر بودن شماره صفحه و اندازه صفحه
    private void validatePage(int page, int size) {
        if (page < 0 || size <= 0) {
            throw new IllegalArgumentException(
                    "Page must be >= 0 and size must be > 0"
            );
        }
    }
}
