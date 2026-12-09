package com.mftplus.hr.personnels.model;

import com.mftplus.hr.core.entity.BaseEntity;
import com.mftplus.hr.personnels.enums.EmployeeStatus;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.LocalDate;

@Entity
@Table(name = "employees")

@Getter
@Setter
@NoArgsConstructor
@SuperBuilder
public class Employee extends BaseEntity {

    @Column(nullable = false, unique = true, length = 50)
    private String personnelCode;

    @Column(nullable = false)
    private LocalDate hireDate;

    @Builder.Default
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private EmployeeStatus status = EmployeeStatus.ACTIVE;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "person_id", nullable = false, unique = true)
    private Person person;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "department_id", nullable = false)
    private Department department;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "position_id", nullable = false)
    private Position position;
}