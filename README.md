# 📋 Task Manager REST API

A **Spring Boot REST API** for managing tasks with **Users, Categories, and Priorities**.  
Built using **clean architecture**, **DTO-based responses**, and **global exception handling**.

---

## 🚀 Features

- CRUD operations for:
  - Users
  - Categories
  - Priorities
  - Tasks
- Task status management (`PENDING`, `IN_PROGRESS`, `DONE`)
- DTO-based request & response (no entity leakage)
- Centralized global exception handling
- Input validation using Jakarta Validation
- In-memory H2 database
- Swagger/OpenAPI documentation

---

## 🛠️ Tech Stack

- Java 17
- Spring Boot 3
- Spring Data JPA
- Hibernate
- H2 Database
- Lombok
- Spring Validation
- Swagger (Springdoc OpenAPI)

---

## 📁 Project Structure

com.example.taskmanager
├── controller # REST controllers
├── service # Service interfaces
├── service.impl # Service implementations
├── repository # JPA repositories
├── entity # JPA entities
├── dto # Request & response DTOs
├── enums # Enums (TaskStatus)
└── exception # Custom & global exceptions

---

## 🔄 API Design Principles

- Controllers expose **DTOs only**
- Entities are internal to persistence layer
- Business logic resides in service layer
- Centralized exception handling
- Clean separation of concerns

---

## 📌 Available Endpoints

### 👤 User APIs
POST /api/users
GET /api/users
GET /api/users/{id}
PUT /api/users/{id}
DELETE /api/users/{id}
### 🗂️ Category APIs
POST /api/categories
GET /api/categories
GET /api/categories/{id}
PUT /api/categories/{id}
DELETE /api/categories/{id}
### 🚦 Priority APIs
POST /api/priorities
GET /api/priorities
GET /api/priorities/{id}
PUT /api/priorities/{id}
DELETE /api/priorities/{id}

### ✅ Task APIs
POST /api/tasks
GET /api/tasks
GET /api/tasks/{id}
PUT /api/tasks/{id}
PUT /api/tasks/{id}/status
DELETE /api/tasks/{id}


