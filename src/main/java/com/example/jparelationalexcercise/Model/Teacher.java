package com.example.jparelationalexcercise.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.util.Set;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Teacher {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(columnDefinition = "varchar(20)", nullable = false)
    private String name;

    @Min(value = 18, message = "age must be more than 18")
    @Column(columnDefinition = "int", nullable = false)
    private Integer age;

    @Column(columnDefinition = "varchar(20)", nullable = false, unique = true)
    private String email;

    @Column(columnDefinition = "double", nullable = false)
    private Double salary;

    @OneToOne(mappedBy = "teacher", cascade = CascadeType.ALL, orphanRemoval = true)
    private Address address;

    @OneToMany(mappedBy = "teacher", cascade = CascadeType.ALL)
    private Set<Course> courses;
}
