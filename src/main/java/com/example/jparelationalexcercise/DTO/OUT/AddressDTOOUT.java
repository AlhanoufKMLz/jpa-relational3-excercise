package com.example.jparelationalexcercise.DTO.OUT;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class AddressDTOOUT {

    private String area;

    private String street;

    private Integer buildingNumber;
}
