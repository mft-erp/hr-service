
package com.mftplus.hr.personnels.service;

import com.mftplus.hr.personnels.dto.request.DepartmentRequest;
import com.mftplus.hr.personnels.dto.response.DepartmentResponse;
import com.mftplus.hr.personnels.mapper.DepartmentMapper;
import com.mftplus.hr.personnels.model.Department;
import com.mftplus.hr.personnels.model.Employee;
import com.mftplus.hr.personnels.repository.DepartmentRepository;
import com.mftplus.hr.personnels.repository.EmployeeRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * سرویس مدیریت دپارتمان‌ها.
 * عملیات ثبت، ویرایش، حذف و دریافت اطلاعات دپارتمان‌ها را انجام می‌دهد.
 */
@Service
@Transactional
public class DepartmentService {

    private final DepartmentRepository repository;
    private final EmployeeRepository employeeRepository;
    private final DepartmentMapper mapper;

    public DepartmentService(
            DepartmentRepository repository,
            EmployeeRepository employeeRepository,
            DepartmentMapper mapper) {
        this.repository = repository;
        this.employeeRepository = employeeRepository;
        this.mapper = mapper;
    }

    // ثبت یک دپارتمان جدید
    public DepartmentResponse save(DepartmentRequest request) {
        if (repository.existsByCode(request.code())) {
            throw new IllegalArgumentException(
                    "Department code already exists: " + request.code()
            );
        }

        Department department = mapper.toEntity(request);

        department.setParent(findParentById(request.parentId()));
        department.setManager(findManagerById(request.managerId()));

        Department savedDepartment = repository.save(department);

        return mapper.toDto(savedDepartment);
    }

    // ثبت چند دپارتمان
    public List<DepartmentResponse> saveAll(
            List<DepartmentRequest> requests) {

        List<Department> departments = new ArrayList<>();

        for (DepartmentRequest request : requests) {
            if (repository.existsByCode(request.code())) {
                throw new IllegalArgumentException(
                        "Department code already exists: " + request.code()
                );
            }

            Department department = mapper.toEntity(request);

            department.setParent(findParentById(request.parentId()));
            department.setManager(findManagerById(request.managerId()));

            departments.add(department);
        }

        List<Department> savedDepartments =
                repository.saveAll(departments);

        return mapper.toResponseList(savedDepartments);
    }

    // ویرایش یک دپارتمان موجود
    public DepartmentResponse update(
            UUID id,
            DepartmentRequest request) {

        Department existingDepartment = findEntityById(id);

        if (!existingDepartment.getCode().equals(request.code())
                && repository.existsByCode(request.code())) {
            throw new IllegalArgumentException(
                    "Department code already exists: " + request.code()
            );
        }

        validateParent(id, request.parentId());

        existingDepartment.setCode(request.code());
        existingDepartment.setName(request.name());
        existingDepartment.setDescription(request.description());
        existingDepartment.setActive(request.active());
        existingDepartment.setParent(findParentById(request.parentId()));
        existingDepartment.setManager(findManagerById(request.managerId()));

        Department updatedDepartment =
                repository.save(existingDepartment);

        return mapper.toDto(updatedDepartment);
    }

    // ویرایش چند دپارتمان موجود
    public List<DepartmentResponse> updateAll(
            Map<UUID, DepartmentRequest> requests) {

        List<Department> departments = new ArrayList<>();

        for (Map.Entry<UUID, DepartmentRequest> entry
                : requests.entrySet()) {

            UUID id = entry.getKey();
            DepartmentRequest request = entry.getValue();

            Department existingDepartment = findEntityById(id);

            if (!existingDepartment.getCode().equals(request.code())
                    && repository.existsByCode(request.code())) {
                throw new IllegalArgumentException(
                        "Department code already exists: " + request.code()
                );
            }

            validateParent(id, request.parentId());

            existingDepartment.setCode(request.code());
            existingDepartment.setName(request.name());
            existingDepartment.setDescription(request.description());
            existingDepartment.setActive(request.active());
            existingDepartment.setParent(
                    findParentById(request.parentId())
            );
            existingDepartment.setManager(
                    findManagerById(request.managerId())
            );

            departments.add(existingDepartment);
        }

        List<Department> updatedDepartments =
                repository.saveAll(departments);

        return mapper.toResponseList(updatedDepartments);
    }

    // حذف یک دپارتمان
    public void deleteById(UUID id) {
        findEntityById(id);
        repository.deleteById(id);
    }

    // حذف چند دپارتمان
    public void deleteAllById(List<UUID> ids) {
        for (UUID id : ids) {
            findEntityById(id);
        }

        repository.deleteAllById(ids);
    }

    // دریافت تمام دپارتمان‌ها
    @Transactional(readOnly = true)
    public List<DepartmentResponse> findAll() {
        return mapper.toResponseList(repository.findAll());
    }

    // دریافت دپارتمان‌ها به‌صورت صفحه‌بندی‌شده
    @Transactional(readOnly = true)
    public List<DepartmentResponse> findAll(int page, int size) {
        validatePage(page, size);

        List<Department> departments = repository.findAll(
                PageRequest.of(page, size)
        ).getContent();

        return mapper.toResponseList(departments);
    }

    // دریافت یک دپارتمان با شناسه
    @Transactional(readOnly = true)
    public DepartmentResponse findById(UUID id) {
        return mapper.toDto(findEntityById(id));
    }

    // پیدا کردن Entity دپارتمان
    private Department findEntityById(UUID id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Department not found: " + id
                ));
    }

    // پیدا کردن دپارتمان والد
    private Department findParentById(UUID parentId) {
        if (parentId == null) {
            return null;
        }

        return findEntityById(parentId);
    }

    // پیدا کردن مدیر دپارتمان
    private Employee findManagerById(UUID managerId) {
        if (managerId == null) {
            return null;
        }

        return employeeRepository.findById(managerId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Employee not found: " + managerId
                ));
    }

    // جلوگیری از انتخاب خود دپارتمان به‌عنوان والد خودش
    private void validateParent(UUID departmentId, UUID parentId) {
        if (departmentId.equals(parentId)) {
            throw new IllegalArgumentException(
                    "A department cannot be its own parent."
            );
        }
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
