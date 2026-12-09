package com.mftplus.hr.personnels.service;

import com.mftplus.hr.personnels.model.Person;
import com.mftplus.hr.personnels.repository.PersonRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

/**
 * این کلاس منطق مربوط به مدیریت اطلاعات هویتی اشخاص را انجام می‌دهد.
 * امکان دریافت اشخاص، جست‌وجو بر اساس شناسه و کد ملی
 * و ذخیره اطلاعات شخص را فراهم می‌کند.
 */
@Service
@Transactional
public class PersonService {

    private final PersonRepository personRepository;
    public PersonService(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    /**
     * تمام اشخاص ثبت‌شده را دریافت می‌کند.
     */
    @Transactional(readOnly = true)
    public List<Person> findAll() {
        return personRepository.findAll();
    }

    /**
     * شخص را با شناسه پیدا می‌کند.
     */
    @Transactional(readOnly = true)
    public Person findById(UUID id) {
        return personRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Person not found: " + id
                        ));
    }

    /**
     * شخص را با کد ملی پیدا می‌کند.
     */
    @Transactional(readOnly = true)
    public Person findByNationalCode(String nationalCode) {
        return personRepository.findByNationalCode(nationalCode)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Person not found: " + nationalCode
                        ));
    }

    /**
     * شخص را ذخیره می‌کند؛ ابتدا تکراری نبودن کد ملی بررسی می‌شود.
     */
    public Person save(Person person) {

        // بررسی می‌کند آیا کد ملی قبلاً ثبت شده است.
        if (personRepository.existsByNationalCode(
                person.getNationalCode())) {

            // اگر کد ملی تکراری باشد، ذخیره انجام نمی‌شود.
            throw new IllegalArgumentException(
                    "National code already exists: "
                            + person.getNationalCode()
            );
        }

        // اگر کد ملی تکراری نباشد، شخص ذخیره می‌شود.
        return personRepository.save(person);
    }
}