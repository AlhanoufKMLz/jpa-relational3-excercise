package com.example.jparelationalexcercise.DTO.OUT;

import com.example.jparelationalexcercise.Model.Address;
import com.example.jparelationalexcercise.Model.Course;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class TeacherDTOOUT {

    private Integer id;

    private String name;

    private Integer age;

    private String email;

    private Double salary;

    private AddressDTOOUT address;

    private Set<CourseDTOOUT> courses;
}
