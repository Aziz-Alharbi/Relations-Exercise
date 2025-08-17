package com.example.onetoone.DTO;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor

public class TeacherDTO {

    @NotEmpty(message = "name should not be empty")
    private String name;


}
