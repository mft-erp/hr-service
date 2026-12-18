package com.mftplus.hr.personnels.controller;

import com.mftplus.hr.personnels.model.Department;
import com.mftplus.hr.personnels.service.DepartmentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

/**
 * کنترلر REST دپارتمان‌ها.
 * درخواست‌های HTTP مربوط به مدیریت دپارتمان‌ها را دریافت می‌کند.
 */
@RestController
@RequestMapping("/api/departments")
public class DepartmentRestController {

    // سرویس مدیریت دپارتمان‌ها
    private final DepartmentService service;

    public DepartmentRestController(DepartmentService service) {
        this.service = service;
    }

    // ثبت یک دپارتمان
    @PostMapping
    public ResponseEntity<Department> save(
            @RequestBody Department department) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.save(department));
    }

    // ثبت چند دپارتمان
    @PostMapping("/all")
    public ResponseEntity<List<Department>> saveAll(
            @RequestBody List<Department> departments) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.saveAll(departments));
    }

    // ویرایش یک دپارتمان
    @PutMapping("/{id}")
    public ResponseEntity<Department> update(
            @PathVariable UUID id,
            @RequestBody Department department) {
        return ResponseEntity.ok(service.update(id, department));
    }

    // ویرایش چند دپارتمان
    @PutMapping("/all")
    public ResponseEntity<List<Department>> updateAll(
            @RequestBody List<Department> departments) {
        return ResponseEntity.ok(service.updateAll(departments));
    }

    // حذف یک دپارتمان
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable UUID id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    // حذف چند دپارتمان
    @DeleteMapping("/all")
    public ResponseEntity<Void> deleteAllById(
            @RequestBody List<UUID> ids) {
        service.deleteAllById(ids);
        return ResponseEntity.noContent().build();
    }

    // دریافت همه دپارتمان‌ها
    @GetMapping
    public ResponseEntity<List<Department>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    // دریافت دپارتمان‌ها با صفحه‌بندی
    @GetMapping("/page")
    public ResponseEntity<List<Department>> findAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(service.findAll(page, size));
    }
}
