package com.mftplus.hr.personnels.controller;

import com.mftplus.hr.personnels.model.Position;
import com.mftplus.hr.personnels.service.PositionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

/**
 * کنترلر REST عنوان‌های شغلی.
 * درخواست‌های HTTP مربوط به عنوان‌های شغلی را دریافت می‌کند.
 */
@RestController
@RequestMapping("/api/positions")
public class PositionRestController {

    // سرویس مدیریت عنوان‌های شغلی
    private final PositionService service;

    public PositionRestController(PositionService service) {
        this.service = service;
    }

    // ثبت یک عنوان شغلی
    @PostMapping
    public ResponseEntity<Position> save(@RequestBody Position position) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.save(position));
    }

    // ثبت چند عنوان شغلی
    @PostMapping("/all")
    public ResponseEntity<List<Position>> saveAll(
            @RequestBody List<Position> positions) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.saveAll(positions));
    }

    // ویرایش یک عنوان شغلی
    @PutMapping("/{id}")
    public ResponseEntity<Position> update(
            @PathVariable UUID id,
            @RequestBody Position position) {
        return ResponseEntity.ok(service.update(id, position));
    }

    // ویرایش چند عنوان شغلی
    @PutMapping("/all")
    public ResponseEntity<List<Position>> updateAll(
            @RequestBody List<Position> positions) {
        return ResponseEntity.ok(service.updateAll(positions));
    }

    // حذف یک عنوان شغلی
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable UUID id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    // حذف چند عنوان شغلی
    @DeleteMapping("/all")
    public ResponseEntity<Void> deleteAllById(
            @RequestBody List<UUID> ids) {
        service.deleteAllById(ids);
        return ResponseEntity.noContent().build();
    }

    // دریافت همه عنوان‌های شغلی
    @GetMapping
    public ResponseEntity<List<Position>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    // دریافت عنوان‌های شغلی با صفحه‌بندی
    @GetMapping("/page")
    public ResponseEntity<List<Position>> findAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(service.findAll(page, size));
    }
}
