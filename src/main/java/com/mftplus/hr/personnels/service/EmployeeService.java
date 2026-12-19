package com.mftplus.hr.personnels.service;

import com.mftplus.hr.personnels.model.Employee;
import com.mftplus.hr.personnels.repository.EmployeeRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

/**
 * سرویس مدیریت کارمندان.
 * عملیات ثبت، ویرایش، حذف و دریافت اطلاعات کارمندان را انجام می‌دهد.
 */
@Service
@Transactional
public class EmployeeService {

    private final EmployeeRepository repository;

    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    // ثبت یک کارمند
    public Employee save(Employee employee) {
        if (repository.existsByPersonnelCode(employee.getPersonnelCode())) {
            throw new IllegalArgumentException(
                    "Personnel code already exists: "
                            + employee.getPersonnelCode()
            );
        }
        return repository.save(employee);
    }

    // ثبت چند کارمند
    public List<Employee> saveAll(List<Employee> employees) {
        return repository.saveAll(employees);
    }

    // ویرایش یک کارمند موجود
    public Employee update(UUID id, Employee employee) {
        findById(id);
        employee.setId(id);
        return repository.save(employee);
    }

    // ویرایش چند کارمند موجود
    public List<Employee> updateAll(List<Employee> employees) {
        for (Employee employee : employees) {
            if (employee.getId() == null) {
                throw new IllegalArgumentException(
                        "Employee ID is required for update"
                );
            }
            findById(employee.getId());
        }
        return repository.saveAll(employees);
    }

    // حذف یک کارمند
    public void deleteById(UUID id) {
        findById(id);
        repository.deleteById(id);
    }

    // حذف چند کارمند
    public void deleteAllById(List<UUID> ids) {
        for (UUID id : ids) {
            findById(id);
        }
        repository.deleteAllById(ids);
    }

    // دریافت همه کارمندان
    @Transactional(readOnly = true)
    public List<Employee> findAll() {
        return repository.findAll();
    }

    // دریافت کارمندان به‌صورت صفحه‌بندی‌شده
    @Transactional(readOnly = true)
    public List<Employee> findAll(int page, int size) {
        validatePage(page, size);
        return repository.findAll(PageRequest.of(page, size)).getContent();
    }

    // پیدا کردن کارمند با شناسه
    @Transactional(readOnly = true)
    public Employee findById(UUID id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Employee not found: " + id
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
