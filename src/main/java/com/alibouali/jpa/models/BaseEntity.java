package com.alibouali.jpa.models;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;

@SuperBuilder
@MappedSuperclass
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "Author_Tbl")
public class BaseEntity {

    @Id
    @GeneratedValue


    private Integer id;

    private LocalDateTime createdAt;

    private LocalDateTime lastModified;

    private String createdBy;
    private String lastModifiedBy;
}
