package com.mftplus.hr.personnels.model;

import com.mftplus.hr.core.entity.BaseEntity;
import com.mftplus.hr.personnels.enums.ContractStatus;
import com.mftplus.hr.personnels.enums.ContractType;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "employment_contracts")

@Getter
@Setter
@NoArgsConstructor
@SuperBuilder
public class EmploymentContract extends BaseEntity {

    @Column(nullable = false, unique = true, length = 50)
    private String contractNumber;

    @Column(nullable = false)
    private LocalDate startDate;

    private LocalDate endDate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private ContractType type;

    @Builder.Default
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private ContractStatus status = ContractStatus.DRAFT;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal baseSalary;

    @Column(nullable = false, precision = 5, scale = 2)
    private BigDecimal weeklyWorkingHours;

    @Column(length = 500)
    private String description;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "employee_id", nullable = false)
    private Employee employee;
}
