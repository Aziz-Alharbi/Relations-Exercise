package com.example.onetoone.DTO;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor

public class StudentDTO {

    @NotEmpty(message = "name should not be empty")
    private String name;

    @NotNull(message = "age should not be null")
    private Integer age;

    @NotEmpty(message = "major should not be empty")
    private String major;
}
