package com.mftplus.hr.core.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.io.Serializable;
import java.time.Instant;
import java.util.UUID;

@MappedSuperclass

@NoArgsConstructor
@Getter
@Setter
@ToString
@SuperBuilder
public class BaseEntity implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    protected UUID id;

    @JsonIgnore
    private Instant createdAt;

    @JsonIgnore
    private Instant updatedAt;

    @JsonIgnore
    private Instant deletedAt;

    @Builder.Default
    @Column(name="deleted")
    private boolean deleted =  false;

    @Version
    @JsonIgnore
    private Long version;
}
