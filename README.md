# 📚 Library API - Spring Boot

REST API for managing authors and books.

## 🚀 Technologies

- Java 17
- Spring Boot
- Spring Data JPA
- PostgreSQL
- Maven
- Bean Validation

## 📌 Features

- CRUD for Authors
- CRUD for Books
- Relationship Author ↔ Books
- DTO pattern
- Global Exception Handling
- Pagination
- Validation

## ⚙️ How to Run

1. Clone repository
2. Configure PostgreSQL
3. Run:

mvn spring-boot:run

## 📖 API Endpoints

### Create Author
POST /authors

### Create Book
POST /books

### List Books (paginated)
GET /books?page=0&size=5
