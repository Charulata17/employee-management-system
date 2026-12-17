# Employee Management System
A RSETful Employee Management System Developed using **Java,Spring Boot,Spring Data JPA,
Hibernate,and MySQL**.This application provides APIs to manage employee records with validation,pagination,sorting,searching and centralized exception handling.

## Technologies Used ##

-Java 17
-Spring Boot 4.2.0
-Spring Data JPA
-Hibernate
-MySQL 8.0
-Maven
-REST API
-Swagger/OpenAPI
-Spring Boot Validation
-Eclipse IDE
-Postman

## Features ##

-Create, retrieve, update, and delete employee records.
-DTO-Based request and response handling.
-Input validation for employee details.
-Duplicate email handling.
-Centralized exception handling.
-Pagination and sorting.
-Search employees by first name.
-Filter employees by department.
-Search employees within salary range.
-Application health monitoring using Spring Boot Actator.
-Secure database credential configuration using environment variables.

## Employee Details ##

The application manages the following employee information:

-Employee ID
-First Name
-Last Name 
-Email
-Salary
-Department 

## API Endpoints ##

API Endpoints

Base URL: http://localhost:8080

## POST

/api/employees/dto

Create employee

## GET

/api/employees/dto

Get all employees

## GET

/api/employees/dto/{id}

Get employee by ID

## PUT

/api/employees/dto/{id}

Update employee

## DELETE

/api/employees/dto/{id}

Delete employee

## GET

/api/employees/dto/page

Pagination and sorting

## GET

/api/employees/dto/department/{department}

Filter by department

## GET

/api/employees/dto/search?name={name}

Search by first name

## GET

/api/employees/dto/search/salary?minSalary={min}&maxSalary={max}

Search by salary range

## Database Configuration

-This project uses MySQL

1.Create a MySQL database named employee_db.
2.Configure the database connection in application.properties.
3.Provide database credentials throgh environment variables.

## How to Run the Project ##

-Clone the repository:
git clone https://github.com/Charulata17/employee-management-system.git

-Open the project in Eclipse or another Java IDE.

-Ensure Java 17 or a compatible newer JDK and Maven are installed.

-Configure MySQL and the required environment variables.

-Build the project:
mvn clean install

-Run the Spring Boot application.

-The application will start at:
http://localhost:8080

## API Documentation

Swagger UI:
http://localhost:8080/swagger-ui/index.html

## Actuator Endpoints

Application health:
http://localhost:8080/actuator/health

Application information:
http://localhost:8080/actuator/info

## Exception Handling

The application provides centralized exception handling for:

- Resource not found errors.
- Validation failures.
- Duplicate email errors.
- Invalid JSON requests.
- Invalid pagination and sorting parameters.
- Unexpected server errors.

## Author
Charulata Sudhakar Chougale
GitHub: https://github.com/Charulata17



*This project was developed as a practical implementation of Java backend development concepts using Spring Boot and REST APIs.*












