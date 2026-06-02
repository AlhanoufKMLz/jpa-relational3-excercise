package com.example.jparelationalexcercise.DTO.IN;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class StudentDTOIN {

    @NotEmpty(message = "Name must not be empty")
    private String name;

    @NotNull(message = "Age must not be null")
    @Min(value = 18, message = "Age must be more than 18")
    private Integer age;

    @NotNull(message = "Major must not be null")
    private String major;
}
