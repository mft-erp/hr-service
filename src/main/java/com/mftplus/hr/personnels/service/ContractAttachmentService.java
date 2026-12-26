
package com.mftplus.hr.personnels.service;

import com.mftplus.hr.personnels.dto.request.ContractAttachmentRequest;
import com.mftplus.hr.personnels.dto.response.ContractAttachmentResponse;
import com.mftplus.hr.personnels.mapper.ContractAttachmentMapper;
import com.mftplus.hr.personnels.model.ContractAttachment;
import com.mftplus.hr.personnels.model.EmploymentContract;
import com.mftplus.hr.personnels.repository.ContractAttachmentRepository;
import com.mftplus.hr.personnels.repository.EmploymentContractRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * سرویس مدیریت پیوست‌های قرارداد.
 * عملیات ثبت، ویرایش، حذف و دریافت پیوست‌ها را انجام می‌دهد.
 */
@Service
@Transactional
public class ContractAttachmentService {

    private final ContractAttachmentRepository repository;
    private final EmploymentContractRepository contractRepository;
    private final ContractAttachmentMapper mapper;

    public ContractAttachmentService(
            ContractAttachmentRepository repository,
            EmploymentContractRepository contractRepository,
            ContractAttachmentMapper mapper) {
        this.repository = repository;
        this.contractRepository = contractRepository;
        this.mapper = mapper;
    }

    // ثبت یک پیوست
    public ContractAttachmentResponse save(
            ContractAttachmentRequest request) {

        ContractAttachment attachment = mapper.toEntity(request);
        attachment.setEmploymentContract(
                findContractById(request.employmentContractId())
        );

        ContractAttachment savedAttachment =
                repository.save(attachment);

        return mapper.toDto(savedAttachment);
    }

    // ثبت چند پیوست
    public List<ContractAttachmentResponse> saveAll(
            List<ContractAttachmentRequest> requests) {

        List<ContractAttachment> attachments = new ArrayList<>();

        for (ContractAttachmentRequest request : requests) {
            ContractAttachment attachment = mapper.toEntity(request);
            attachment.setEmploymentContract(
                    findContractById(request.employmentContractId())
            );

            attachments.add(attachment);
        }

        List<ContractAttachment> savedAttachments =
                repository.saveAll(attachments);

        return mapper.toResponseList(savedAttachments);
    }

    // ویرایش یک پیوست
    public ContractAttachmentResponse update(
            UUID id,
            ContractAttachmentRequest request) {

        ContractAttachment existingAttachment = findEntityById(id);

        existingAttachment.setFileName(request.fileName());
        existingAttachment.setStorageKey(request.storageKey());
        existingAttachment.setEmploymentContract(
                findContractById(request.employmentContractId())
        );

        ContractAttachment updatedAttachment =
                repository.save(existingAttachment);

        return mapper.toDto(updatedAttachment);
    }

    // ویرایش چند پیوست
    public List<ContractAttachmentResponse> updateAll(
            Map<UUID, ContractAttachmentRequest> requests) {

        List<ContractAttachment> attachments = new ArrayList<>();

        for (Map.Entry<UUID, ContractAttachmentRequest> entry
                : requests.entrySet()) {

            UUID id = entry.getKey();
            ContractAttachmentRequest request = entry.getValue();

            ContractAttachment existingAttachment = findEntityById(id);

            existingAttachment.setFileName(request.fileName());
            existingAttachment.setStorageKey(request.storageKey());
            existingAttachment.setEmploymentContract(
                    findContractById(request.employmentContractId())
            );

            attachments.add(existingAttachment);
        }

        List<ContractAttachment> updatedAttachments =
                repository.saveAll(attachments);

        return mapper.toResponseList(updatedAttachments);
    }

    // حذف یک پیوست
    public void deleteById(UUID id) {
        findEntityById(id);
        repository.deleteById(id);
    }

    // حذف چند پیوست
    public void deleteAllById(List<UUID> ids) {
        for (UUID id : ids) {
            findEntityById(id);
        }

        repository.deleteAllById(ids);
    }

    // دریافت تمام پیوست‌ها
    @Transactional(readOnly = true)
    public List<ContractAttachmentResponse> findAll() {
        return mapper.toResponseList(repository.findAll());
    }

    // دریافت پیوست‌ها به‌صورت صفحه‌بندی‌شده
    @Transactional(readOnly = true)
    public List<ContractAttachmentResponse> findAll(
            int page,
            int size) {

        validatePage(page, size);

        List<ContractAttachment> attachments = repository.findAll(
                PageRequest.of(page, size)
        ).getContent();

        return mapper.toResponseList(attachments);
    }

    // دریافت یک پیوست با شناسه
    @Transactional(readOnly = true)
    public ContractAttachmentResponse findById(UUID id) {
        return mapper.toDto(findEntityById(id));
    }

    // پیدا کردن قرارداد مرتبط با پیوست
    private EmploymentContract findContractById(UUID contractId) {
        return contractRepository.findById(contractId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Employment contract not found: " + contractId
                ));
    }

    // پیدا کردن Entity پیوست
    private ContractAttachment findEntityById(UUID id) {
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
