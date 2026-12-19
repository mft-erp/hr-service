
package com.mftplus.hr.personnels.controller;

import com.mftplus.hr.personnels.model.EmploymentContract;
import com.mftplus.hr.personnels.service.EmploymentContractService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

/**
 * کنترلر REST قراردادهای استخدامی.
 * درخواست‌های HTTP مربوط به مدیریت قراردادها را دریافت می‌کند.
 */
@RestController
@RequestMapping("/api/employment-contracts")
public class EmploymentContractRestController {

    // سرویس مدیریت قراردادهای استخدامی
    private final EmploymentContractService service;

    public EmploymentContractRestController(
            EmploymentContractService service) {
        this.service = service;
    }

    // ثبت یک قرارداد
    @PostMapping
    public ResponseEntity<EmploymentContract> save(
            @RequestBody EmploymentContract contract) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.save(contract));
    }

    // ثبت چند قرارداد
    @PostMapping("/all")
    public ResponseEntity<List<EmploymentContract>> saveAll(
            @RequestBody List<EmploymentContract> contracts) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.saveAll(contracts));
    }

    // ویرایش یک قرارداد
    @PutMapping("/{id}")
    public ResponseEntity<EmploymentContract> update(
            @PathVariable UUID id,
            @RequestBody EmploymentContract contract) {
        return ResponseEntity.ok(service.update(id, contract));
    }

    // ویرایش چند قرارداد
    @PutMapping("/all")
    public ResponseEntity<List<EmploymentContract>> updateAll(
            @RequestBody List<EmploymentContract> contracts) {
        return ResponseEntity.ok(service.updateAll(contracts));
    }

    // حذف یک قرارداد
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable UUID id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    // حذف چند قرارداد
    @DeleteMapping("/all")
    public ResponseEntity<Void> deleteAllById(
            @RequestBody List<UUID> ids) {
        service.deleteAllById(ids);
        return ResponseEntity.noContent().build();
    }

    // دریافت همه قراردادها
    @GetMapping
    public ResponseEntity<List<EmploymentContract>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    // دریافت قراردادها با صفحه‌بندی
    @GetMapping("/page")
    public ResponseEntity<List<EmploymentContract>> findAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(service.findAll(page, size));
    }
}
