
package com.mftplus.hr.personnels.service;

import com.mftplus.hr.personnels.dto.request.PersonRequest;
import com.mftplus.hr.personnels.dto.response.PersonResponse;
import com.mftplus.hr.personnels.mapper.PersonMapper;
import com.mftplus.hr.personnels.model.Person;
import com.mftplus.hr.personnels.repository.PersonRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * سرویس مدیریت اشخاص.
 * عملیات ثبت، ویرایش، حذف و دریافت اطلاعات اشخاص را انجام می‌دهد.
 */
@Service
@Transactional
public class PersonService {

    private final PersonRepository repository;
    private final PersonMapper mapper;

    public PersonService(
            PersonRepository repository,
            PersonMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    // ثبت یک شخص جدید
    public PersonResponse save(PersonRequest request) {
        Person person = mapper.toEntity(request);
        Person savedPerson = repository.save(person);

        return mapper.toDto(savedPerson);
    }

    // ثبت چند شخص به‌صورت هم‌زمان
    public List<PersonResponse> saveAll(List<PersonRequest> requests) {
        List<Person> persons = mapper.toEntityList(requests);
        List<Person> savedPersons = repository.saveAll(persons);

        return mapper.toResponseList(savedPersons);
    }

    // ویرایش یک شخص موجود
    public PersonResponse update(UUID id, PersonRequest request) {
        Person existingPerson = findEntityById(id);

        existingPerson.setFirstName(request.firstName());
        existingPerson.setLastName(request.lastName());
        existingPerson.setNationalCode(request.nationalCode());
        existingPerson.setBirthDate(request.birthDate());
        existingPerson.setMobile(request.mobile());
        existingPerson.setEmail(request.email());
        existingPerson.setAddress(request.address());

        Person updatedPerson = repository.save(existingPerson);

        return mapper.toDto(updatedPerson);
    }

    // ویرایش چند شخص موجود با استفاده از شناسه هر شخص
    public List<PersonResponse> updateAll(
            Map<UUID, PersonRequest> requests) {

        List<Person> persons = new ArrayList<>();

        for (Map.Entry<UUID, PersonRequest> entry : requests.entrySet()) {
            UUID id = entry.getKey();
            PersonRequest request = entry.getValue();

            Person existingPerson = findEntityById(id);

            existingPerson.setFirstName(request.firstName());
            existingPerson.setLastName(request.lastName());
            existingPerson.setNationalCode(request.nationalCode());
            existingPerson.setBirthDate(request.birthDate());
            existingPerson.setMobile(request.mobile());
            existingPerson.setEmail(request.email());
            existingPerson.setAddress(request.address());

            persons.add(existingPerson);
        }

        List<Person> updatedPersons = repository.saveAll(persons);

        return mapper.toResponseList(updatedPersons);
    }

    // حذف شخص با شناسه
    public void deleteById(UUID id) {
        findEntityById(id);
        repository.deleteById(id);
    }

    // حذف چند شخص با شناسه‌های دریافتی
    public void deleteAllById(List<UUID> ids) {
        for (UUID id : ids) {
            findEntityById(id);
        }

        repository.deleteAllById(ids);
    }

    // دریافت همه اشخاص
    @Transactional(readOnly = true)
    public List<PersonResponse> findAll() {
        return mapper.toResponseList(repository.findAll());
    }

    // دریافت اشخاص به‌صورت صفحه‌بندی‌شده
    @Transactional(readOnly = true)
    public List<PersonResponse> findAll(int page, int size) {
        validatePage(page, size);

        List<Person> persons = repository.findAll(
                PageRequest.of(page, size)
        ).getContent();

        return mapper.toResponseList(persons);
    }

    // دریافت شخص به‌صورت Response DTO
    @Transactional(readOnly = true)
    public PersonResponse findById(UUID id) {
        return mapper.toDto(findEntityById(id));
    }

    // پیدا کردن Entity شخص با شناسه
    private Person findEntityById(UUID id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Person not found: " + id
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
