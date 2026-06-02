package com.example.jparelationalexcercise.DTO.OUT;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class StudentDTOOUT {

    private Integer id;

    private String name;

    private Integer age;

    private String major;

    private Set<CourseDTOOUT> courses;
}
