package dev.akash.employee_directory.repository;

import dev.akash.employee_directory.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Integer> {}

// Controller -> Service -> Repository

