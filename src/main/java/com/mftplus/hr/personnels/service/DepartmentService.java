package com.mftplus.hr.personnels.service;

import com.mftplus.hr.personnels.model.Department;
import com.mftplus.hr.personnels.repository.DepartmentRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

/**
 * سرویس مدیریت دپارتمان‌ها.
 * عملیات ثبت، ویرایش، حذف و دریافت دپارتمان‌ها را انجام می‌دهد.
 */
@Service
@Transactional
public class DepartmentService {

    private final DepartmentRepository repository;

    public DepartmentService(DepartmentRepository repository) {
        this.repository = repository;
    }

    // ثبت یک دپارتمان
    public Department save(Department department) {
        if (repository.existsByCode(department.getCode())) {
            throw new IllegalArgumentException(
                    "Department code already exists: " + department.getCode()
            );
        }
        return repository.save(department);
    }

    // ثبت چند دپارتمان
    public List<Department> saveAll(List<Department> departments) {
        return repository.saveAll(departments);
    }

    // ویرایش یک دپارتمان موجود
    public Department update(UUID id, Department department) {
        findById(id);
        department.setId(id);
        return repository.save(department);
    }

    // ویرایش چند دپارتمان موجود
    public List<Department> updateAll(List<Department> departments) {
        for (Department department : departments) {
            if (department.getId() == null) {
                throw new IllegalArgumentException(
                        "Department ID is required for update"
                );
            }
            findById(department.getId());
        }
        return repository.saveAll(departments);
    }

    // حذف دپارتمان با شناسه
    public void deleteById(UUID id) {
        findById(id);
        repository.deleteById(id);
    }

    // حذف چند دپارتمان با شناسه
    public void deleteAllById(List<UUID> ids) {
        for (UUID id : ids) {
            findById(id);
        }
        repository.deleteAllById(ids);
    }

    // دریافت همه دپارتمان‌ها
    @Transactional(readOnly = true)
    public List<Department> findAll() {
        return repository.findAll();
    }

    // دریافت دپارتمان‌ها به‌صورت صفحه‌بندی‌شده
    @Transactional(readOnly = true)
    public List<Department> findAll(int page, int size) {
        validatePage(page, size);
        return repository.findAll(PageRequest.of(page, size)).getContent();
    }

    // پیدا کردن دپارتمان با شناسه
    @Transactional(readOnly = true)
    public Department findById(UUID id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Department not found: " + id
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
