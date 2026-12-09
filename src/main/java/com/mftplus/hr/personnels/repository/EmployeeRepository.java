package com.mftplus.hr.personnels.repository;

import com.mftplus.hr.personnels.enums.EmployeeStatus;
import com.mftplus.hr.personnels.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
/**
 * این اینترفیس برای دسترسی به اطلاعات کارمندان و جست‌وجوی آن‌ها
 * بر اساس کد پرسنلی، دپارتمان، سمت شغلی و وضعیت همکاری است.
 */
public interface EmployeeRepository
        extends JpaRepository<Employee, UUID> {
    //پیدا کردن با کد پرسنلی
    Optional<Employee> findByPersonnelCode(String personnelCode);
    //بررسی تکراری بودن کد پرسنلی
    boolean existsByPersonnelCode(String personnelCode);
    //کارمندان یک دپارتمان را پیدا می‌کند
    List<Employee> findAllByDepartmentId(UUID departmentId);
    //کارمندان یک سمت شغلی را پیدا می‌کند
    List<Employee> findAllByPositionId(UUID positionId);
    //کارمندان را بر اساس وضعیتشان فیلتر می‌کند
    List<Employee> findAllByStatus(EmployeeStatus status);
}
