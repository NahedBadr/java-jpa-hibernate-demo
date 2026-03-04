package com.alibouali.jpa.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@EqualsAndHashCode
@SuperBuilder
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Lecture   extends BaseEntity{



    private String name;

    @ManyToOne
    @JoinColumn(name="section_id")
    private Section section;

    @OneToOne
    @JoinColumn(name="resourse_id")
    private Resources resource;
}
