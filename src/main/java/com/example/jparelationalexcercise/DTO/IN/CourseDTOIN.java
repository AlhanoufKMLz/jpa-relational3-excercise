package com.example.jparelationalexcercise.DTO.IN;

import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class CourseDTOIN {

    @NotEmpty(message = "Name must not be empty")
    private String name;
}
