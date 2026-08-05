package dev.akash.employee_management.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import lombok.extern.slf4j.Slf4j;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Slf4j
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;

    @NotEmpty
    private String name;

    @NotEmpty(message = "Position cannot be empty.")
    private String position;

    @Email(message = "Please enter a valid email.")
    @NotEmpty(message = "Email cannot be empty.")
    private String email;

    @Enumerated(EnumType.STRING)
    private Department department;

}
