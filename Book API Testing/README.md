# Book API Testing

## Problem Statement

The objective of this project is to develop and rigorously test a secure, RESTful API using Spring Boot. The application is designed to manage users and books, providing essential functionalities such as user registration, authentication, role-based access control, and core CRUD operations. 

A primary focus of this project is the implementation of comprehensive testing strategies to ensure application reliability, security, and correctness. 

### Key Requirements & Features

1. **User Management & Security:**
   - Implement user registration and retrieval endpoints (`/api/users/register`, `/api/users/all`).
   - Secure endpoints using Spring Security, implementing `UserDetailsService`.
   - Store passwords securely using an appropriate password encoder.

2. **Data Persistence:**
   - Use Spring Data JPA for data access.
   - Configure an H2 in-memory database for rapid development and testing.

3. **Comprehensive Testing (Core Focus):**
   - Write unit and integration tests for all layers of the application (Controller, Service, Repository).
   - Utilize `@WebMvcTest` to test web layers and REST controllers independently.
   - Utilize `@DataJpaTest` to test JPA repository functionalities.
   - Utilize Spring Security test utilities to ensure endpoints are appropriately secured and accessible only by authorized roles.

4. **API Endpoints:**
   - `POST /api/users/register`: Register a new user.
   - `GET /api/users/all`: Retrieve all users (secured).
   - `GET /api/ping` & `GET /api/ding`: Basic health check/utility endpoints.
   - *(Future Scope)*: Implement Book management endpoints (Create, Read, Update, Delete books).

## Technology Stack
- Java
- Spring Boot (Web, Data JPA, Security)
- H2 Database
- Lombok
- Spring Boot Test Framework (JUnit, Mockito)
