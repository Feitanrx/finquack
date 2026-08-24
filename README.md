# FinQuack API

A RESTful personal finance management API built with Java and Quarkus.

FinTrack is a backend project designed to manage users, financial categories, and transactions while applying good practices in REST API development, object-relational mapping, validation, and business rules.

> 🚧 This project is currently under development.

---

## 🚀 Technologies

- Java
- Quarkus
- Hibernate ORM with Panache
- Jakarta REST (JAX-RS)
- Jakarta Persistence (JPA)
- Jakarta Bean Validation
- MariaDB
- Maven
- Swagger / OpenAPI

---

## 📌 Features

### Users

- Create users
- List all users
- Find users by ID
- Find users by name
- Find users by email
- Update user information
- Change password
- Password recovery

### Categories

- Create categories
- Associate categories with users
- List categories belonging to a specific user
- Validate category ownership

### Transactions

- Create financial transactions
- Associate transactions with users
- Associate transactions with categories
- Support income and expense transaction types
- Automatically record transaction creation time
- Validate that a category belongs to the user creating the transaction

---

## 🏗️ Project Structure

The project follows a layered architecture:

```text
src/main/java
└── br.com.finquack
    ├── entity
    │   ├── Usuario.java
    │   ├── Category.java
    │   └── Transaction.java
    │
    ├── repository
    │   ├── UsuarioRepository.java
    │   ├── CategoryRepository.java
    │   └── TransactionRepository.java
    │
    ├── service
    │   ├── UsuarioService.java
    │   ├── CategoryService.java
    │   └── TransactionService.java
    │
    └── resource
        ├── UsuarioResource.java
        ├── CategoryResource.java
        └── TransactionResource.java
