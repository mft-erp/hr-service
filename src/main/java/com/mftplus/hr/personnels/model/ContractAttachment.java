package com.mftplus.hr.personnels.model;

import com.mftplus.hr.core.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "contract_attachments")

@Getter
@Setter
@NoArgsConstructor
@SuperBuilder
public class ContractAttachment extends BaseEntity {

    @Column(nullable = false, length = 255)
    private String fileName;

    @Column(nullable = false, length = 500)
    private String storageKey;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "employment_contract_id", nullable = false)
    private EmploymentContract employmentContract;
}
