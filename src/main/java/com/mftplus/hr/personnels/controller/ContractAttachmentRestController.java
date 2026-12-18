package com.mftplus.hr.personnels.controller;

import com.mftplus.hr.personnels.model.ContractAttachment;
import com.mftplus.hr.personnels.service.ContractAttachmentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

/**
 * کنترلر REST پیوست‌های قرارداد.
 * درخواست‌های HTTP مربوط به مدیریت پیوست‌های قرارداد را دریافت می‌کند.
 */
@RestController
@RequestMapping("/api/contract-attachments")
public class ContractAttachmentRestController {

    // سرویس مدیریت پیوست‌های قرارداد
    private final ContractAttachmentService service;

    public ContractAttachmentRestController(
            ContractAttachmentService service) {
        this.service = service;
    }

    // ثبت یک پیوست
    @PostMapping
    public ResponseEntity<ContractAttachment> save(
            @RequestBody ContractAttachment attachment) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.save(attachment));
    }

    // ثبت چند پیوست
    @PostMapping("/all")
    public ResponseEntity<List<ContractAttachment>> saveAll(
            @RequestBody List<ContractAttachment> attachments) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.saveAll(attachments));
    }

    // ویرایش یک پیوست
    @PutMapping("/{id}")
    public ResponseEntity<ContractAttachment> update(
            @PathVariable UUID id,
            @RequestBody ContractAttachment attachment) {
        return ResponseEntity.ok(service.update(id, attachment));
    }

    // ویرایش چند پیوست
    @PutMapping("/all")
    public ResponseEntity<List<ContractAttachment>> updateAll(
            @RequestBody List<ContractAttachment> attachments) {
        return ResponseEntity.ok(service.updateAll(attachments));
    }

    // حذف یک پیوست
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable UUID id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    // حذف چند پیوست
    @DeleteMapping("/all")
    public ResponseEntity<Void> deleteAllById(
            @RequestBody List<UUID> ids) {
        service.deleteAllById(ids);
        return ResponseEntity.noContent().build();
    }

    // دریافت همه پیوست‌ها
    @GetMapping
    public ResponseEntity<List<ContractAttachment>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    // دریافت پیوست‌ها با صفحه‌بندی
    @GetMapping("/page")
    public ResponseEntity<List<ContractAttachment>> findAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(service.findAll(page, size));
    }
}
