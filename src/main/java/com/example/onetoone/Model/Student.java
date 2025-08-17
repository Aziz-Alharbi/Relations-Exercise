package com.example.onetoone.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotEmpty(message = "name should not be empty")
    @Column(columnDefinition = "varchar(30) not null")
    private String name;

    @NotNull(message = "age should not be null")
    @Column(columnDefinition = "int not null")
    private Integer age;

    @NotEmpty(message = "major should not be empty")
    @Column(columnDefinition = "varchar(40) not null")
    private String major;

    @ManyToMany
    private Set<Course> courses;
}
