# Employee Management System (REST API)

## Problem Overview

Build a RESTful API for managing employees in an organization using **Spring Boot**, **Spring Data JPA**, and an **H2 Database**. The application should allow administrators to perform CRUD operations on employee records, validate input data, and provide meaningful error responses.

---

# Objective

Develop a Spring Boot application that provides RESTful endpoints for employee management.

The application should:

- Store employee information in an H2 database.
- Perform Create, Read, Update, and Delete (CRUD) operations.
- Validate incoming request data.
- Handle exceptions using a global exception handler.
- Generate API documentation using Swagger (SpringDoc OpenAPI).

---

# Technologies

- Java
- Spring Boot
- Spring Web
- Spring Data JPA
- H2 Database
- Lombok
- Jakarta Validation
- SpringDoc OpenAPI (Swagger)

---

# Employee Entity

| Field | Type | Constraints |
|--------|------|-------------|
| id | Integer | Auto Generated |
| name | String | Cannot be Empty |
| position | String | Cannot be Empty |
| email | String | Valid Email, Cannot be Empty |
| department | Enum | HR, IT, MARKETING |

---

# Department Enum

```java
HR
IT
MARKETING
```

---

# REST Endpoints

## 1. Create Employee

**Method**

```
POST
```

**URL**

```
/api/employees
```

**Description**

Create a new employee.

---

## 2. Create Multiple Employees

**Method**

```
POST
```

**URL**

```
/api/employees/bulk
```

**Description**

Create multiple employee records.

---

## 3. Get All Employees

**Method**

```
GET
```

**URL**

```
/api/employees
```

**Description**

Retrieve all employees.

---

## 4. Get Employee By ID

**Method**

```
GET
```

**URL**

```
/api/employees/{id}
```

**Description**

Retrieve a specific employee using its ID.

---

## 5. Update Employee

**Method**

```
PUT
```

**URL**

```
/api/employees/{id}
```

**Description**

Update an existing employee.

---

## 6. Delete Employee

**Method**

```
DELETE
```

**URL**

```
/api/employees/{id}
```

**Description**

Delete an employee by ID.

---

## 7. Delete All Employees

**Method**

```
DELETE
```

**URL**

```
/api/employees/deleteAll
```

**Description**

Delete all employee records.

---

# Validation Rules

- Name cannot be empty.
- Position cannot be empty.
- Email must be valid.
- Email cannot be empty.

---

# Exception Handling

Implement a Global Exception Handler that returns meaningful JSON responses.

Example:

```json
{
  "message": "Employee not found with id : 5",
  "status": 404
}
```

Validation Example:

```json
{
  "message": "Name cannot be empty.",
  "status": 400
}
```

---

# Sample Request

```json
{
  "name": "Akash Nath",
  "position": "Software Engineer",
  "email": "akash@gmail.com",
  "department": "IT"
}
```

---

# Sample Response

```json
{
  "id": 1,
  "name": "Akash Nath",
  "position": "Software Engineer",
  "email": "akash@gmail.com",
  "department": "IT"
}
```

---

# Project Structure

```
employee_management
│
├── Controller
│   └── EmployeeController.java
│
├── Entity
│   ├── Employee.java
│   └── Department.java
│
├── Repository
│   └── EmployeeRepository.java
│
├── Service
│   └── EmployeeService.java
│
├── Exception
│   ├── ExceptionResponse.java
│   ├── GlobalExceptionHandler.java
│   └── NotFoundException.java
│
├── EmployeeManagementApplication.java
│
└── application.properties
```

---

# Bonus Features

- Input validation using Jakarta Validation.
- Global exception handling.
- Logging using SLF4J.
- Swagger API documentation.
- H2 database console support.

---

# Expected Outcome

After completing this project, the application should provide a fully functional Employee Management REST API capable of performing CRUD operations with validation, exception handling, logging, and Swagger documentation.