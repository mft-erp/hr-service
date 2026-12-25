
package com.mftplus.hr.personnels.service;

import com.mftplus.hr.personnels.dto.request.EmploymentContractRequest;
import com.mftplus.hr.personnels.dto.response.EmploymentContractResponse;
import com.mftplus.hr.personnels.mapper.EmploymentContractMapper;
import com.mftplus.hr.personnels.model.Employee;
import com.mftplus.hr.personnels.model.EmploymentContract;
import com.mftplus.hr.personnels.repository.EmployeeRepository;
import com.mftplus.hr.personnels.repository.EmploymentContractRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * سرویس مدیریت قراردادهای استخدامی.
 * عملیات ثبت، ویرایش، حذف و دریافت قراردادها را انجام می‌دهد.
 */
@Service
@Transactional
public class EmploymentContractService {

    private final EmploymentContractRepository repository;
    private final EmployeeRepository employeeRepository;
    private final EmploymentContractMapper mapper;

    public EmploymentContractService(
            EmploymentContractRepository repository,
            EmployeeRepository employeeRepository,
            EmploymentContractMapper mapper) {
        this.repository = repository;
        this.employeeRepository = employeeRepository;
        this.mapper = mapper;
    }

    // ثبت یک قرارداد
    public EmploymentContractResponse save(
            EmploymentContractRequest request) {

        if (repository.existsByContractNumber(request.contractNumber())) {
            throw new IllegalArgumentException(
                    "Contract number already exists: "
                            + request.contractNumber()
            );
        }

        EmploymentContract contract = mapper.toEntity(request);
        contract.setEmployee(findEmployeeById(request.employeeId()));

        EmploymentContract savedContract = repository.save(contract);

        return mapper.toDto(savedContract);
    }

    // ثبت چند قرارداد
    public List<EmploymentContractResponse> saveAll(
            List<EmploymentContractRequest> requests) {

        List<EmploymentContract> contracts = new ArrayList<>();

        for (EmploymentContractRequest request : requests) {
            if (repository.existsByContractNumber(
                    request.contractNumber())) {
                throw new IllegalArgumentException(
                        "Contract number already exists: "
                                + request.contractNumber()
                );
            }

            EmploymentContract contract = mapper.toEntity(request);
            contract.setEmployee(findEmployeeById(request.employeeId()));

            contracts.add(contract);
        }

        List<EmploymentContract> savedContracts =
                repository.saveAll(contracts);

        return mapper.toResponseList(savedContracts);
    }

    // ویرایش یک قرارداد
    public EmploymentContractResponse update(
            UUID id,
            EmploymentContractRequest request) {

        EmploymentContract existingContract = findEntityById(id);

        if (!existingContract.getContractNumber()
                .equals(request.contractNumber())
                && repository.existsByContractNumber(
                request.contractNumber())) {
            throw new IllegalArgumentException(
                    "Contract number already exists: "
                            + request.contractNumber()
            );
        }

        existingContract.setContractNumber(request.contractNumber());
        existingContract.setStartDate(request.startDate());
        existingContract.setEndDate(request.endDate());
        existingContract.setType(request.type());
        existingContract.setStatus(request.status());
        existingContract.setBaseSalary(request.baseSalary());
        existingContract.setWeeklyWorkingHours(
                request.weeklyWorkingHours()
        );
        existingContract.setDescription(request.description());
        existingContract.setEmployee(
                findEmployeeById(request.employeeId())
        );

        EmploymentContract updatedContract =
                repository.save(existingContract);

        return mapper.toDto(updatedContract);
    }

    // ویرایش چند قرارداد
    public List<EmploymentContractResponse> updateAll(
            Map<UUID, EmploymentContractRequest> requests) {

        List<EmploymentContract> contracts = new ArrayList<>();

        for (Map.Entry<UUID, EmploymentContractRequest> entry
                : requests.entrySet()) {

            UUID id = entry.getKey();
            EmploymentContractRequest request = entry.getValue();

            EmploymentContract existingContract = findEntityById(id);

            if (!existingContract.getContractNumber()
                    .equals(request.contractNumber())
                    && repository.existsByContractNumber(
                    request.contractNumber())) {
                throw new IllegalArgumentException(
                        "Contract number already exists: "
                                + request.contractNumber()
                );
            }

            existingContract.setContractNumber(
                    request.contractNumber()
            );
            existingContract.setStartDate(request.startDate());
            existingContract.setEndDate(request.endDate());
            existingContract.setType(request.type());
            existingContract.setStatus(request.status());
            existingContract.setBaseSalary(request.baseSalary());
            existingContract.setWeeklyWorkingHours(
                    request.weeklyWorkingHours()
            );
            existingContract.setDescription(request.description());
            existingContract.setEmployee(
                    findEmployeeById(request.employeeId())
            );

            contracts.add(existingContract);
        }

        List<EmploymentContract> updatedContracts =
                repository.saveAll(contracts);

        return mapper.toResponseList(updatedContracts);
    }

    // حذف یک قرارداد
    public void deleteById(UUID id) {
        findEntityById(id);
        repository.deleteById(id);
    }

    // حذف چند قرارداد
    public void deleteAllById(List<UUID> ids) {
        for (UUID id : ids) {
            findEntityById(id);
        }

        repository.deleteAllById(ids);
    }

    // دریافت تمام قراردادها
    @Transactional(readOnly = true)
    public List<EmploymentContractResponse> findAll() {
        return mapper.toResponseList(repository.findAll());
    }

    // دریافت قراردادها به‌صورت صفحه‌بندی‌شده
    @Transactional(readOnly = true)
    public List<EmploymentContractResponse> findAll(
            int page,
            int size) {

        validatePage(page, size);

        List<EmploymentContract> contracts = repository.findAll(
                PageRequest.of(page, size)
        ).getContent();

        return mapper.toResponseList(contracts);
    }

    // دریافت یک قرارداد با شناسه
    @Transactional(readOnly = true)
    public EmploymentContractResponse findById(UUID id) {
        return mapper.toDto(findEntityById(id));
    }

    // پیدا کردن کارمند مرتبط با قرارداد
    private Employee findEmployeeById(UUID employeeId) {
        return employeeRepository.findById(employeeId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Employee not found: " + employeeId
                ));
    }

    // پیدا کردن Entity قرارداد
    private EmploymentContract findEntityById(UUID id) {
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
