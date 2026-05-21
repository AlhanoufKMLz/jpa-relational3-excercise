package com.example.jparelationalexcercise.DTO.IN;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class AddressDTOIN {

    @NotEmpty(message = "Area must not be empty")
    private String area;

    @NotEmpty(message = "Street must not be empty")
    private String street;

    @NotNull(message = "Building number must not be null")
    private Integer buildingNumber;
}
