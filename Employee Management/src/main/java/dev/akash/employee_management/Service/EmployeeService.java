package dev.akash.employee_management.Service;

import dev.akash.employee_management.Entity.Employee;
import dev.akash.employee_management.Exception.NotFoundException;
import dev.akash.employee_management.Repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeRepository repository;

    private static final Logger log = LoggerFactory.getLogger(EmployeeService.class);

    public List<Employee> getAllEmployee() {

        List<Employee> employees = repository.findAll();

        log.info("{} employees fetched successfully.", employees.size());

        return employees;
    }

    public Employee getEmployeeById(Integer id) {

        Employee employee = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Employee not found with id : " + id));

        log.info("Employee fetched successfully with id : {}", id);

        return employee;
    }

    public Employee createEmployee(Employee employee) {

        Employee savedEmployee = repository.save(employee);

        log.info("Employee created successfully with id : {}", savedEmployee.getId());

        return savedEmployee;
    }

    public List<Employee> createEmployeeList(List<Employee> employees) {

        List<Employee> savedEmployees = repository.saveAll(employees);

        log.info("{} employees created successfully.", savedEmployees.size());

        return savedEmployees;
    }

    public Employee updateEmployee(Integer id, Employee employee) {

        Employee existingEmployee = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Employee not found with id : " + id));

        existingEmployee.setName(employee.getName());
        existingEmployee.setPosition(employee.getPosition());
        existingEmployee.setEmail(employee.getEmail());
        existingEmployee.setDepartment(employee.getDepartment());

        Employee updatedEmployee = repository.save(existingEmployee);

        log.info("Employee updated successfully with id : {}", id);

        return updatedEmployee;
    }

    public void deleteEmployee(Integer id) {

        Employee existingEmployee = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Employee not found with id : " + id));

        repository.delete(existingEmployee);

        log.info("Employee deleted successfully with id : {}", id);
    }

    public void deleteAllEmployee() {

        repository.deleteAll();

        log.info("All employees deleted successfully.");
    }
}