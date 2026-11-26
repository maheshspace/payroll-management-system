# Payroll Management System

A microservices-based Payroll Management System developed using Java, Spring Boot, Spring Cloud OpenFeign, Spring Cloud Gateway, Spring Security, JWT and MySQL.

## Project Overview

This project demonstrates a distributed payroll application built using independently deployable Spring Boot microservices.

It supports employee management, attendance tracking, payroll generation, JWT-based authentication and role-based authorization.


## Architecture

The application follows a microservices architecture consisting of five independently deployable Spring Boot services.

```mermaid
flowchart TD
    A[Client / Postman] --> B[API Gateway :8080]

    B -->|Authentication| C[Auth Service :8084]
    B --> D[Employee Service :8081]
    B --> E[Attendance Service :8082]
    B --> F[Payroll Service :8083]

    F -->|OpenFeign| D
    F -->|OpenFeign| E

    D --> G[(employee_db)]
    E --> H[(attendance_db)]
    F --> I[(payroll_db)]

    C -.->|JWT Token| A
    B -.->|JWT Validation and RBAC| B
```

### Service Communication

- Client requests enter through API Gateway.
- Auth Service generates JWT tokens.
- API Gateway validates JWT tokens and enforces role-based authorization.
- Payroll Service retrieves employee details and attendance information through OpenFeign.
- Each business service manages its own database.


The application consists of five services:

1. **Employee Service** – Manages employee information and CRUD operations.
2. **Attendance Service** – Maintains employee attendance records and calculates monthly present days.
3. **Payroll Service** – Generates and manages monthly payroll records. It retrieves employee and attendance information using OpenFeign.
4. **Auth Service** – Authenticates demo users and generates JWT tokens.
5. **API Gateway** – Provides a single entry point for client requests, routing, request logging, custom headers and JWT-based security.

## Technology Stack

- Java 21
- Spring Boot
- Spring MVC
- Spring Data JPA
- Hibernate
- Spring Cloud Gateway
- Spring Cloud OpenFeign
- Spring Security
- JWT Authentication
- Role-Based Access Control (RBAC)
- MySQL
- Maven
- STS / Eclipse
- Postman

## Microservices and Ports

| Service | Port | Database |
|---|---:|---|
| API Gateway | 8080 | — |
| Employee Service | 8081 | employee_db |
| Attendance Service | 8082 | attendance_db |
| Payroll Service | 8083 | payroll_db |
| Auth Service | 8084 | — |

Each business service maintains its own database.

## Key Features

### Employee Management
- Create employee records
- Retrieve employee details
- Update employee information
- Delete employee records

### Attendance Management
- Record employee attendance
- Retrieve attendance information
- Calculate monthly present days
- Track PRESENT and ABSENT status

### Payroll Management
- Generate monthly payroll
- Retrieve payroll by ID
- Retrieve payroll by employee
- Retrieve payroll by month and year
- Update and delete payroll records
- Calculate net salary after deductions

Current net salary calculation:

`Net Salary = Basic Salary - Deductions`

Attendance is retrieved and stored with payroll, but attendance-based salary proration is not implemented yet.

### Inter-Service Communication
- Payroll Service communicates with Employee Service using OpenFeign.
- Payroll Service communicates with Attendance Service using OpenFeign.
- Services communicate through REST APIs.

### API Gateway
- Centralized routing
- Global request logging
- Custom request header
- Routes requests to individual microservices

### Security
- JWT token generation
- JWT token validation at API Gateway
- Role-based authorization
- Admin and User roles
- Stateless request security

Demo credentials:

| Username | Password | Role |
|---|---|---|
| admin | admin123 | ROLE_ADMIN |
| user | user123 | ROLE_USER |

These are development-only demo credentials.

## API Endpoints

All business APIs can be accessed through API Gateway at `http://localhost:8080`.

### Authentication

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/auth/login` | Generate JWT token |

Example login request:

```json
{
  "username": "admin",
  "password": "admin123"
}
```

### Employee Service

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/employees` | Create employee |
| GET | `/api/employees` | Get all employees |
| GET | `/api/employees/{id}` | Get employee by ID |
| PUT | `/api/employees/{id}` | Update employee |
| DELETE | `/api/employees/{id}` | Delete employee |

### Attendance Service

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/attendance` | Create attendance |
| GET | `/api/attendance` | Get all attendance |
| GET | `/api/attendance/{id}` | Get attendance by ID |
| PUT | `/api/attendance/{id}` | Update attendance |
| DELETE | `/api/attendance/{id}` | Delete attendance |
| GET | `/api/attendance/employee/{employeeId}/present-days?month=11&year=2026` | Get monthly present days |

### Payroll Service

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/payroll` | Generate payroll |
| GET | `/api/payroll` | Get all payroll records |
| GET | `/api/payroll/{id}` | Get payroll by ID |
| GET | `/api/payroll/employee/{employeeId}` | Get payroll by employee |
| GET | `/api/payroll/period?month=11&year=2026` | Get payroll by month and year |
| PUT | `/api/payroll/{id}` | Update payroll |
| DELETE | `/api/payroll/{id}` | Delete payroll |

Protected endpoints require an access token in the Authorization header:

`Authorization: Bearer <JWT_TOKEN>`

## Role-Based Authorization

| Role | Employee APIs | Attendance APIs | Payroll APIs |
|---|---|---|---|
| ADMIN | Allowed | Allowed | Allowed |
| USER | Allowed | Allowed | Forbidden |

The login endpoint is publicly accessible.

## How to Run the Project

### Prerequisites

- Java 21
- Maven
- MySQL
- Spring Tool Suite (STS)
- Postman

### Database Setup

Create the following databases in MySQL:

```sql
CREATE DATABASE employee_db;
CREATE DATABASE attendance_db;
CREATE DATABASE payroll_db;
```

Configure database connection properties in each business service's `application.properties`.

Configure the JWT secret consistently in Auth Service and API Gateway using a secure environment variable. Do not commit real credentials or secrets.

### Startup Order

Start the applications in this order:

1. Employee Service – 8081
2. Attendance Service – 8082
3. Payroll Service – 8083
4. Auth Service – 8084
5. API Gateway – 8080

### Testing

Use Postman to:

1. Log in using the demo credentials.
2. Copy the generated JWT token.
3. Add the token as a Bearer Token for protected APIs.
4. Test Employee CRUD operations.
5. Test Attendance CRUD and monthly present-day calculation.
6. Generate payroll and verify Employee and Attendance service communication.
7. Test Admin and User permissions.

## Future Enhancements

- BCrypt password encryption
- Database-driven user authentication
- Attendance-based salary calculation
- Centralized exception handling
- Service discovery using Eureka
- Circuit breaker using Resilience4j
- Docker containerization
- Unit and integration testing

## Learning Outcomes

This project demonstrates practical implementation of:

- Microservices architecture
- RESTful API development
- Spring Data JPA and Hibernate
- Service-to-service communication
- API Gateway
- JWT authentication
- Role-based access control
- Database integration
- API testing using Postman

## Author

Java Developer

**Project:** Payroll Management System  
**Architecture:** Microservices  
**Language:** Java 21  
**Framework:** Spring Boot
