package com.mftplus.hr.personnels.service;

import com.mftplus.hr.personnels.model.ContractAttachment;
import com.mftplus.hr.personnels.repository.ContractAttachmentRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

/**
 * سرویس مدیریت پیوست‌های قرارداد.
 * عملیات ثبت، ویرایش، حذف و دریافت اطلاعات پیوست‌ها را انجام می‌دهد.
 */
@Service
@Transactional
public class ContractAttachmentService {

    private final ContractAttachmentRepository repository;

    public ContractAttachmentService(
            ContractAttachmentRepository repository) {
        this.repository = repository;
    }

    // ثبت یک پیوست قرارداد
    public ContractAttachment save(ContractAttachment attachment) {
        return repository.save(attachment);
    }

    // ثبت چند پیوست قرارداد
    public List<ContractAttachment> saveAll(
            List<ContractAttachment> attachments) {
        return repository.saveAll(attachments);
    }

    // ویرایش یک پیوست موجود
    public ContractAttachment update(
            UUID id, ContractAttachment attachment) {
        findById(id);
        attachment.setId(id);
        return repository.save(attachment);
    }

    // ویرایش چند پیوست موجود
    public List<ContractAttachment> updateAll(
            List<ContractAttachment> attachments) {
        for (ContractAttachment attachment : attachments) {
            if (attachment.getId() == null) {
                throw new IllegalArgumentException(
                        "Attachment ID is required for update"
                );
            }
            findById(attachment.getId());
        }
        return repository.saveAll(attachments);
    }

    // حذف یک پیوست
    public void deleteById(UUID id) {
        findById(id);
        repository.deleteById(id);
    }

    // حذف چند پیوست
    public void deleteAllById(List<UUID> ids) {
        for (UUID id : ids) {
            findById(id);
        }
        repository.deleteAllById(ids);
    }

    // دریافت همه پیوست‌ها
    @Transactional(readOnly = true)
    public List<ContractAttachment> findAll() {
        return repository.findAll();
    }

    // دریافت پیوست‌ها به‌صورت صفحه‌بندی‌شده
    @Transactional(readOnly = true)
    public List<ContractAttachment> findAll(int page, int size) {
        validatePage(page, size);
        return repository.findAll(PageRequest.of(page, size)).getContent();
    }

    // پیدا کردن پیوست با شناسه
    @Transactional(readOnly = true)
    public ContractAttachment findById(UUID id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Contract attachment not found: " + id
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
