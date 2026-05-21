package com.example.jparelationalexcercise.DTO.IN;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class TeacherDTOIN {

    @NotEmpty(message = "Name must not be empty")
    private String name;

    @NotNull(message = "Age must not be null")
    @Min(value = 18, message = "Age must be more than 18")
    private Integer age;

    @Email(message = "Invalid email")
    private String email;

    @NotNull(message = "Salary must not be null")
    @Positive(message = "Salary must be positive number")
    private Double salary;

}
