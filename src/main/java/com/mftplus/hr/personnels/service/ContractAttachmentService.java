package com.mftplus.hr.personnels.service;

import com.mftplus.hr.personnels.model.ContractAttachment;
import com.mftplus.hr.personnels.repository.ContractAttachmentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

/**
 * این کلاس منطق مربوط به مدیریت پیوست‌های قراردادهای استخدامی را انجام می‌دهد.
 * عملیات دریافت، جست‌وجو و ذخیره پیوست‌ها از طریق Repository انجام می‌شود.
 */
@Service
@Transactional
public class ContractAttachmentService {

    private final ContractAttachmentRepository attachmentRepository;
    public ContractAttachmentService(
            ContractAttachmentRepository attachmentRepository) {
        this.attachmentRepository = attachmentRepository;
    }

    /**
     * تمام پیوست‌های ثبت‌شده را دریافت می‌کند.
     */
    @Transactional(readOnly = true)
    public List<ContractAttachment> findAll() {
        return attachmentRepository.findAll();
    }

    /**
     * پیوست را با شناسه پیدا می‌کند.
     * اگر پیوست وجود نداشته باشد، خطا ایجاد می‌شود.
     */
    @Transactional(readOnly = true)
    public ContractAttachment findById(UUID id) {
        return attachmentRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Attachment not found: " + id
                        ));
    }

    /**
     * تمام پیوست‌های مربوط به یک قرارداد مشخص را دریافت می‌کند.
     */
    @Transactional(readOnly = true)
    public List<ContractAttachment> findByContractId(UUID contractId) {
        return attachmentRepository
                .findAllByEmploymentContractId(contractId);
    }

    /**
     * یک پیوست را در دیتابیس ذخیره می‌کند.
     */
    public ContractAttachment save(ContractAttachment attachment) {
        return attachmentRepository.save(attachment);
    }
}