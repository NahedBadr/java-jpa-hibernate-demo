package com.alibouali.jpa.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.List;


@EqualsAndHashCode
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class Section  extends BaseEntity

{




    private String name;


    private int sectionorder;

    @ManyToOne
    @JoinColumn(name = "course_id")

    private  Course course;

    @OneToMany(mappedBy = "section")
    private List<Lecture> lecture;
}
