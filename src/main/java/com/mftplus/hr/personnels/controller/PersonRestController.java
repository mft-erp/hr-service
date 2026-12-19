package com.mftplus.hr.personnels.controller;

import com.mftplus.hr.personnels.model.Person;
import com.mftplus.hr.personnels.service.PersonService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

/**
 * کنترلر REST اشخاص.
 * درخواست‌های HTTP مربوط به ثبت، ویرایش، حذف
 * و دریافت اطلاعات اشخاص را مدیریت می‌کند.
 */
@RestController
@RequestMapping("/api/persons")
public class PersonRestController {

    // سرویس انجام عملیات اشخاص
    private final PersonService service;

    public PersonRestController(PersonService service) {
        this.service = service;
    }

    // ثبت یک شخص
    @PostMapping
    public ResponseEntity<Person> save(
            @RequestBody Person person) {

        Person savedPerson = service.save(person);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(savedPerson);
    }

    // ثبت چند شخص
    @PostMapping("/all")
    public ResponseEntity<List<Person>> saveAll(
            @RequestBody List<Person> persons) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(service.saveAll(persons));
    }

    // ویرایش یک شخص با شناسه
    @PutMapping("/{id}")
    public ResponseEntity<Person> update(
            @PathVariable UUID id,
            @RequestBody Person person) {

        return ResponseEntity.ok(
                service.update(id, person)
        );
    }

    // ویرایش چند شخص
    @PutMapping("/all")
    public ResponseEntity<List<Person>> updateAll(
            @RequestBody List<Person> persons) {

        return ResponseEntity.ok(
                service.updateAll(persons)
        );
    }

    // حذف یک شخص با شناسه
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(
            @PathVariable UUID id) {

        service.deleteById(id);

        return ResponseEntity.noContent().build();
    }

    // حذف چند شخص با شناسه‌ها
    @DeleteMapping("/all")
    public ResponseEntity<Void> deleteAllById(
            @RequestBody List<UUID> ids) {

        service.deleteAllById(ids);

        return ResponseEntity.noContent().build();
    }

    // دریافت همه اشخاص
    @GetMapping
    public ResponseEntity<List<Person>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    // دریافت اشخاص با صفحه‌بندی
    @GetMapping("/page")
    public ResponseEntity<List<Person>> findAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        return ResponseEntity.ok(
                service.findAll(page, size)
        );
    }
}
