package com.example.onetoone.DTO;

import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CourseDTO {

    @NotEmpty(message = "name should not be empty")
    private String name;

    private Integer teacherId;   // reference teacher
}
