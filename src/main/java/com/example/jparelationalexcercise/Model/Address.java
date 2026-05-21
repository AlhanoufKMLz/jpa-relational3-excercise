package com.example.jparelationalexcercise.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "customer_profile")
public class Address {

    @Id
    private Integer id;

    @Column(columnDefinition = "varchar(20)", nullable = false, unique = true)
    private String area;

    @Column(columnDefinition = "varchar(20)", nullable = false)
    private String street;

    @Column(columnDefinition = "int", nullable = false)
    private Integer buildingNumber;

    @OneToOne
    @MapsId
    @JoinColumn(name = "teacher_id")
    @JsonIgnore
    private Teacher teacher;
}
