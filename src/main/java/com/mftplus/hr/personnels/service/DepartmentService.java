package com.mftplus.hr.personnels.service;

import com.mftplus.hr.personnels.model.Department;
import com.mftplus.hr.personnels.repository.DepartmentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

/**
 * این کلاس منطق مربوط به مدیریت دپارتمان‌های سازمان را انجام می‌دهد.
 * امکان دریافت، جست‌وجو و ذخیره دپارتمان‌ها را فراهم می‌کند.
 */
@Service
@Transactional
public class DepartmentService {

    private final DepartmentRepository departmentRepository;
    public DepartmentService(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    /**
     * تمام دپارتمان‌های ثبت‌شده را دریافت می‌کند.
     */
    @Transactional(readOnly = true)
    public List<Department> findAll() {
        return departmentRepository.findAll();
    }

    /**
     * دپارتمان را با شناسه پیدا می‌کند.
     */
    @Transactional(readOnly = true)
    public Department findById(UUID id) {
        return departmentRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Department not found: " + id
                        ));
    }

    /**
     * دپارتمان را با کد اختصاصی پیدا می‌کند.
     */
    @Transactional(readOnly = true)
    public Department findByCode(String code) {
        return departmentRepository.findByCode(code)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Department not found: " + code
                        ));
    }

    /**
     * دپارتمان را ذخیره می‌کند؛ ابتدا تکراری نبودن کد بررسی می‌شود.
     */
    public Department save(Department department) {

        // بررسی می‌کند آیا کد دپارتمان قبلاً ثبت شده است.
        if (departmentRepository.existsByCode(department.getCode())) {

            // اگر کد تکراری باشد، ذخیره انجام نمی‌شود.
            throw new IllegalArgumentException(
                    "Department code already exists: "
                            + department.getCode()
            );
        }

        // اگر کد تکراری نباشد، دپارتمان ذخیره می‌شود.
        return departmentRepository.save(department);
    }
}