package com.mftplus.hr.personnels.service;

import com.mftplus.hr.personnels.model.Person;
import com.mftplus.hr.personnels.repository.PersonRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

/**
 * سرویس مدیریت اشخاص.
 * عملیات ثبت، ویرایش، حذف و دریافت اطلاعات اشخاص را انجام می‌دهد.
 * دسترسی به دیتابیس از طریق PersonRepository انجام می‌شود.
 */
@Service
@Transactional
public class PersonService {

    private final PersonRepository repository;

    public PersonService(PersonRepository repository) {
        this.repository = repository;
    }

    // ثبت یک شخص جدید
    public Person save(Person person) {
        return repository.save(person);
    }

    // ثبت چند شخص به‌صورت هم‌زمان
    public List<Person> saveAll(List<Person> persons) {
        return repository.saveAll(persons);
    }

    // ویرایش یک شخص موجود
    public Person update(UUID id, Person person) {
        // ابتدا بررسی می‌کنیم شخص وجود داشته باشد
        findById(id);

        // شناسه رکورد ویرایش‌شونده را حفظ می‌کنیم
        person.setId(id);

        // ذخیره تغییرات
        return repository.save(person);
    }

    // ویرایش چند شخص موجود
    public List<Person> updateAll(List<Person> persons) {
        // ابتدا وجود تمام رکوردها را بررسی می‌کنیم
        for (Person person : persons) {
            if (person.getId() == null) {
                throw new IllegalArgumentException(
                        "Person ID is required for update"
                );
            }

            findById(person.getId());
        }

        // پس از بررسی همه رکوردها، تغییرات را ذخیره می‌کنیم
        return repository.saveAll(persons);
    }

    // حذف شخص با شناسه
    public void deleteById(UUID id) {
        // از حذف شناسه ناموجود جلوگیری می‌کنیم
        findById(id);
        repository.deleteById(id);
    }

    // حذف چند شخص با شناسه‌های دریافتی
    public void deleteAllById(List<UUID> ids) {
        // ابتدا وجود همه شناسه‌ها را بررسی می‌کنیم
        for (UUID id : ids) {
            findById(id);
        }

        // حذف همه رکوردها در یک عملیات
        repository.deleteAllById(ids);
    }

    // دریافت همه اشخاص
    @Transactional(readOnly = true)
    public List<Person> findAll() {
        return repository.findAll();
    }

    // دریافت اشخاص به‌صورت صفحه‌بندی‌شده
    @Transactional(readOnly = true)
    public List<Person> findAll(int page, int size) {
        // شماره صفحه از صفر شروع می‌شود و اندازه باید مثبت باشد
        if (page < 0 || size <= 0) {
            throw new IllegalArgumentException(
                    "Page must be >= 0 and size must be > 0"
            );
        }

        return repository.findAll(
                PageRequest.of(page, size)
        ).getContent();
    }

    // پیدا کردن شخص با شناسه یا ایجاد خطا در صورت نبودن
    @Transactional(readOnly = true)
    public Person findById(UUID id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Person not found: " + id
                        )
                );
    }
}
