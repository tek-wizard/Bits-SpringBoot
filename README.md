# Library Management System

This is a Spring Boot MVC project for managing `Author` and `Book` data. It uses JSP for the views, Spring Data JPA for database access, and H2 for local testing.

## Included

- Add, view, and update authors
- Add, view, and update books
- One-to-many relationship between authors and books
- Sample data loaded at startup
- Custom join query for book and author details
- Unit tests for repository and service layers

## Stack

- Java 22
- Spring Boot 3.3.5
- Spring MVC
- Spring Data JPA
- H2
- JSP / JSTL
- Maven

## Run

```bash
mvn test
mvn package
java -jar target/library-management-0.0.1-SNAPSHOT.jar
```

## URLs

- `http://localhost:8080/authors`
- `http://localhost:8080/books`
- `http://localhost:8080/books/joined-view`
- `http://localhost:8080/h2-console`

## Note

The `src/test` folder is part of the assignment, so it should stay in the project and should not be ignored.
