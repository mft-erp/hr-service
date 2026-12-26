
package com.mftplus.hr.personnels.service;

import com.mftplus.hr.personnels.dto.request.EmployeeRequest;
import com.mftplus.hr.personnels.dto.response.EmployeeResponse;
import com.mftplus.hr.personnels.enums.EmployeeStatus;
import com.mftplus.hr.personnels.mapper.EmployeeMapper;
import com.mftplus.hr.personnels.model.Department;
import com.mftplus.hr.personnels.model.Employee;
import com.mftplus.hr.personnels.model.Person;
import com.mftplus.hr.personnels.model.Position;
import com.mftplus.hr.personnels.repository.DepartmentRepository;
import com.mftplus.hr.personnels.repository.EmployeeRepository;
import com.mftplus.hr.personnels.repository.PersonRepository;
import com.mftplus.hr.personnels.repository.PositionRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * سرویس مدیریت کارکنان.
 * عملیات ثبت، ویرایش، حذف و دریافت اطلاعات کارکنان را انجام می‌دهد.
 */
@Service
@Transactional
public class EmployeeService {

    private final EmployeeRepository repository;
    private final PersonRepository personRepository;
    private final DepartmentRepository departmentRepository;
    private final PositionRepository positionRepository;
    private final EmployeeMapper mapper;

    public EmployeeService(
            EmployeeRepository repository,
            PersonRepository personRepository,
            DepartmentRepository departmentRepository,
            PositionRepository positionRepository,
            EmployeeMapper mapper) {
        this.repository = repository;
        this.personRepository = personRepository;
        this.departmentRepository = departmentRepository;
        this.positionRepository = positionRepository;
        this.mapper = mapper;
    }

    // ثبت یک کارمند
    public EmployeeResponse save(EmployeeRequest request) {
        if (repository.existsByPersonnelCode(request.personnelCode())) {
            throw new IllegalArgumentException(
                    "Employee personnel code already exists: "
                            + request.personnelCode()
            );
        }

        Employee employee = mapper.toEntity(request);
        setRelationships(employee, request);

        Employee savedEmployee = repository.save(employee);

        return mapper.toDto(savedEmployee);
    }

    // ثبت چند کارمند
    public List<EmployeeResponse> saveAll(List<EmployeeRequest> requests) {
        List<Employee> employees = new ArrayList<>();

        for (EmployeeRequest request : requests) {
            if (repository.existsByPersonnelCode(request.personnelCode())) {
                throw new IllegalArgumentException(
                        "Employee personnel code already exists: "
                                + request.personnelCode()
                );
            }

            Employee employee = mapper.toEntity(request);
            setRelationships(employee, request);
            employees.add(employee);
        }

        List<Employee> savedEmployees = repository.saveAll(employees);

        return mapper.toResponseList(savedEmployees);
    }

    // ویرایش یک کارمند
    public EmployeeResponse update(UUID id, EmployeeRequest request) {
        Employee existingEmployee = findEntityById(id);

        if (!existingEmployee.getPersonnelCode()
                .equals(request.personnelCode())
                && repository.existsByPersonnelCode(request.personnelCode())) {
            throw new IllegalArgumentException(
                    "Employee personnel code already exists: "
                            + request.personnelCode()
            );
        }

        existingEmployee.setPersonnelCode(request.personnelCode());
        existingEmployee.setHireDate(request.hireDate());
        existingEmployee.setStatus(request.status());

        setRelationships(existingEmployee, request);

        Employee updatedEmployee = repository.save(existingEmployee);

        return mapper.toDto(updatedEmployee);
    }

    // ویرایش چند کارمند
    public List<EmployeeResponse> updateAll(
            Map<UUID, EmployeeRequest> requests) {

        List<Employee> employees = new ArrayList<>();

        for (Map.Entry<UUID, EmployeeRequest> entry
                : requests.entrySet()) {

            UUID id = entry.getKey();
            EmployeeRequest request = entry.getValue();

            Employee existingEmployee = findEntityById(id);

            if (!existingEmployee.getPersonnelCode()
                    .equals(request.personnelCode())
                    && repository.existsByPersonnelCode(
                    request.personnelCode())) {
                throw new IllegalArgumentException(
                        "Employee personnel code already exists: "
                                + request.personnelCode()
                );
            }

            existingEmployee.setPersonnelCode(request.personnelCode());
            existingEmployee.setHireDate(request.hireDate());
            existingEmployee.setStatus(request.status());

            setRelationships(existingEmployee, request);

            employees.add(existingEmployee);
        }

        List<Employee> updatedEmployees = repository.saveAll(employees);

        return mapper.toResponseList(updatedEmployees);
    }

    // حذف یک کارمند
    public void deleteById(UUID id) {
        findEntityById(id);
        repository.deleteById(id);
    }

    // حذف چند کارمند
    public void deleteAllById(List<UUID> ids) {
        for (UUID id : ids) {
            findEntityById(id);
        }

        repository.deleteAllById(ids);
    }

    // دریافت تمام کارکنان
    @Transactional(readOnly = true)
    public List<EmployeeResponse> findAll() {
        return mapper.toResponseList(repository.findAll());
    }

    // دریافت کارکنان به‌صورت صفحه‌بندی‌شده
    @Transactional(readOnly = true)
    public List<EmployeeResponse> findAll(int page, int size) {
        validatePage(page, size);

        List<Employee> employees = repository.findAll(
                PageRequest.of(page, size)
        ).getContent();

        return mapper.toResponseList(employees);
    }

    // دریافت یک کارمند با شناسه
    @Transactional(readOnly = true)
    public EmployeeResponse findById(UUID id) {
        return mapper.toDto(findEntityById(id));
    }

    // تنظیم ارتباط‌های کارمند با شخص، دپارتمان و عنوان شغلی
    private void setRelationships(
            Employee employee,
            EmployeeRequest request) {

        Person person = personRepository.findById(request.personId())
                .orElseThrow(() -> new IllegalArgumentException(
                        "Person not found: " + request.personId()
                ));

        Department department = departmentRepository
                .findById(request.departmentId())
                .orElseThrow(() -> new IllegalArgumentException(
                        "Department not found: " + request.departmentId()
                ));

        Position position = positionRepository
                .findById(request.positionId())
                .orElseThrow(() -> new IllegalArgumentException(
                        "Position not found: " + request.positionId()
                ));

        employee.setPerson(person);
        employee.setDepartment(department);
        employee.setPosition(position);
    }

    // پیدا کردن Entity کارمند
    private Employee findEntityById(UUID id) {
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
