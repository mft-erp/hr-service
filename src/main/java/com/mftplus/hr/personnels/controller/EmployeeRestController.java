
package com.mftplus.hr.personnels.controller;

import com.mftplus.hr.personnels.model.Employee;
import com.mftplus.hr.personnels.service.EmployeeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

/**
 * کنترلر REST کارمندان.
 * درخواست‌های HTTP مربوط به مدیریت کارمندان را دریافت می‌کند.
 */
@RestController
@RequestMapping("/api/employees")
public class EmployeeRestController {

    // سرویس مدیریت کارمندان
    private final EmployeeService service;

    public EmployeeRestController(EmployeeService service) {
        this.service = service;
    }

    // ثبت یک کارمند
    @PostMapping
    public ResponseEntity<Employee> save(@RequestBody Employee employee) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.save(employee));
    }

    // ثبت چند کارمند
    @PostMapping("/all")
    public ResponseEntity<List<Employee>> saveAll(
            @RequestBody List<Employee> employees) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.saveAll(employees));
    }

    // ویرایش یک کارمند
    @PutMapping("/{id}")
    public ResponseEntity<Employee> update(
            @PathVariable UUID id,
            @RequestBody Employee employee) {
        return ResponseEntity.ok(service.update(id, employee));
    }

    // ویرایش چند کارمند
    @PutMapping("/all")
    public ResponseEntity<List<Employee>> updateAll(
            @RequestBody List<Employee> employees) {
        return ResponseEntity.ok(service.updateAll(employees));
    }

    // حذف یک کارمند
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable UUID id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    // حذف چند کارمند
    @DeleteMapping("/all")
    public ResponseEntity<Void> deleteAllById(
            @RequestBody List<UUID> ids) {
        service.deleteAllById(ids);
        return ResponseEntity.noContent().build();
    }

    // دریافت همه کارمندان
    @GetMapping
    public ResponseEntity<List<Employee>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    // دریافت کارمندان با صفحه‌بندی
    @GetMapping("/page")
    public ResponseEntity<List<Employee>> findAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(service.findAll(page, size));
    }
}
