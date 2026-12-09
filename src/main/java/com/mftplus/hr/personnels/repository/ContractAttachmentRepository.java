
package com.mftplus.hr.personnels.repository;

import com.mftplus.hr.personnels.model.ContractAttachment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;
/**
 * این اینترفیس برای دسترسی به اطلاعات پیوست‌های قراردادهای استخدامی است.
 */
public interface ContractAttachmentRepository
        extends JpaRepository<ContractAttachment, UUID> {
    //تمام پیوست‌های مربوط به یک قرارداد را برمی‌گرداند
    List<ContractAttachment> findAllByEmploymentContractId(
            UUID employmentContractId
    );
}
