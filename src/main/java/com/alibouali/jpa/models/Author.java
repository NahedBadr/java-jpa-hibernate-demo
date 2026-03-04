package com.alibouali.jpa.models;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;
import org.springframework.data.domain.Auditable;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;


@EqualsAndHashCode
@SuperBuilder
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "Author_Tbl")
public class Author  extends BaseEntity{





    @Column(name = "f_name", length = 35)
    private String firstName;

    @Column(name = "l_name")
    private String  lastName;


    private int age ;


    @Column(unique = true ,nullable = false)
    private String email;

    @Column(updatable = false)
    private LocalDateTime createdAt;

    private LocalDateTime lastModified;

    @ManyToMany(mappedBy = "authors")
    private List<Course> courses;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.lastModified = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        this.lastModified = LocalDateTime.now();
    }

}
