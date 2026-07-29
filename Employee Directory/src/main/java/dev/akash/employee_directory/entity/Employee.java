package dev.akash.employee_directory.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "employees")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;

    @Column(name = "emp_name")
    private String name;

    @Enumerated(EnumType.STRING)
    private Department department;

    private String email;

    private LocalDate dateOfBirth;

    private String phoneNumber;

    private BigDecimal salary;



}


// Core -> JDBC
// 2nd layer -> Hibernate (ORM)
// 3rd layer -> Spring Data JPA (Repository)