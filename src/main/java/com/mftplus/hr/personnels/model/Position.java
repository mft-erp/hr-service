package com.mftplus.hr.personnels.model;

import com.mftplus.hr.core.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "positions")

@Getter
@Setter
@NoArgsConstructor
@SuperBuilder
public class Position extends BaseEntity {

    @Column(nullable = false, unique = true, length = 100)
    private String title;

    @Column(length = 500)
    private String description;

    @Builder.Default
    @Column(nullable = false)
    private boolean active = true;
}
