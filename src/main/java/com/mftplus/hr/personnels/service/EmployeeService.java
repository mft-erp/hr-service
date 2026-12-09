package com.mftplus.hr.personnels.service;

import com.mftplus.hr.personnels.enums.EmployeeStatus;
import com.mftplus.hr.personnels.model.Employee;
import com.mftplus.hr.personnels.repository.EmployeeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

/**
 * این کلاس منطق مربوط به مدیریت کارکنان سازمان را انجام می‌دهد.
 * امکان دریافت و جست‌وجوی کارکنان بر اساس شناسه، کد پرسنلی،
 * دپارتمان، سمت شغلی و وضعیت همکاری را فراهم می‌کند.
 */
@Service
@Transactional
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    /**
     * تمام کارکنان را دریافت می‌کند.
     */
    @Transactional(readOnly = true)
    public List<Employee> findAll() {
        return employeeRepository.findAll();
    }

    /**
     * کارمند را با شناسه پیدا می‌کند.
     */
    @Transactional(readOnly = true)
    public Employee findById(UUID id) {
        return employeeRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Employee not found: " + id
                        ));
    }

    /**
     * کارمند را با کد پرسنلی پیدا می‌کند.
     */
    @Transactional(readOnly = true)
    public Employee findByPersonnelCode(String personnelCode) {
        return employeeRepository.findByPersonnelCode(personnelCode)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Employee not found: " + personnelCode
                        ));
    }

    /**
     * کارکنان متعلق به یک دپارتمان مشخص را دریافت می‌کند.
     */
    @Transactional(readOnly = true)
    public List<Employee> findByDepartmentId(UUID departmentId) {
        return employeeRepository.findAllByDepartmentId(departmentId);
    }

    /**
     * کارکنانی را دریافت می‌کند که در یک سمت شغلی مشخص هستند.
     */
    @Transactional(readOnly = true)
    public List<Employee> findByPositionId(UUID positionId) {
        return employeeRepository.findAllByPositionId(positionId);
    }

    /**
     * کارکنان را بر اساس وضعیت همکاری فیلتر می‌کند.
     */
    @Transactional(readOnly = true)
    public List<Employee> findByStatus(EmployeeStatus status) {
        return employeeRepository.findAllByStatus(status);
    }

    /**
     * کارمند را ذخیره می‌کند؛ ابتدا تکراری نبودن کد پرسنلی بررسی می‌شود.
     */
    public Employee save(Employee employee) {

        // بررسی می‌کند آیا کد پرسنلی قبلاً ثبت شده است.
        if (employeeRepository.existsByPersonnelCode(
                employee.getPersonnelCode())) {

            // اگر کد پرسنلی تکراری باشد، ذخیره انجام نمی‌شود.
            throw new IllegalArgumentException(
                    "Personnel code already exists: "
                            + employee.getPersonnelCode()
            );
        }

        // اگر کد تکراری نباشد، کارمند ذخیره می‌شود.
        return employeeRepository.save(employee);
    }
}