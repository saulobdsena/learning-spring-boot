# Learning Spring Boot — To-Do List API

A simple REST API developed to practice back-end development with **Java** and **Spring Boot**.

The project currently allows users to register an account and create personal tasks. Task creation is protected with **HTTP Basic Authentication**, and user passwords are stored as BCrypt hashes.

## Technologies

* Java 21
* Spring Boot 3.5.13
* Spring Web
* Spring Data JPA
* H2 Database
* Hibernate
* Lombok
* BCrypt
* Maven

## Features

* Register a new user
* Prevent duplicated usernames
* Encrypt passwords using BCrypt
* Authenticate users with HTTP Basic Authentication
* Create tasks associated with the authenticated user
* Validate task start and end dates
* Store application data using an H2 in-memory database
* Access the H2 database through its web console

## Project Structure

```text
src/main/java/br/com/saulosena/newtodolist
├── filter
│   └── FilterTaskAuth.java
├── task
│   ├── ITaksRepository.java
│   ├── TaskController.java
│   └── TaskModel.java
├── user
│   ├── IUserRepository.java
│   ├── UserController.java
│   └── UserModel.java
└── NewtodolistApplication.java
```

## Requirements

Before running the project, make sure you have installed:

* Java 21 or later
* Maven 3.9 or later
* Git

## Getting Started

### 1. Clone the repository

```bash
git clone https://github.com/saulobdsena/learning-spring-boot.git
```

### 2. Enter the project directory

```bash
cd learning-spring-boot
```

### 3. Run the application

```bash
mvn spring-boot:run
```

The API will be available at:

```text
http://localhost:8085
```

## API Endpoints

### Register a User

Creates a new user.

```http
POST /users/
```

#### Request body

```json
{
  "name": "John Doe",
  "username": "johndoe",
  "password": "123456"
}
```

#### Example with cURL

```bash
curl -X POST http://localhost:8085/users/ \
  -H "Content-Type: application/json" \
  -d '{
    "name": "John Doe",
    "username": "johndoe",
    "password": "123456"
  }'
```

#### Possible responses

* `201 Created` — user successfully created
* `400 Bad Request` — username already exists

---

### Create a Task

Creates a task for the authenticated user.

```http
POST /tasks/
```

This endpoint requires **HTTP Basic Authentication**.

#### Request body

```json
{
  "title": "Study Spring Boot",
  "description": "Practice controllers, repositories and authentication",
  "priority": "HIGH",
  "startAt": "2026-06-24T10:00:00",
  "entAt": "2026-06-24T12:00:00"
}
```

> The current model uses the property name `entAt`. It must be used exactly as shown in requests.

#### Example with cURL

```bash
curl -X POST http://localhost:8085/tasks/ \
  -u johndoe:123456 \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Study Spring Boot",
    "description": "Practice controllers, repositories and authentication",
    "priority": "HIGH",
    "startAt": "2026-06-24T10:00:00",
    "entAt": "2026-06-24T12:00:00"
  }'
```

#### Validation rules

* The start date must be later than the current date.
* The end date must be later than the current date.
* The end date must be later than the start date.
* The request must contain valid Basic Authentication credentials.

#### Possible responses

* `200 OK` — task successfully created
* `400 Bad Request` — invalid task dates
* `401 Unauthorized` — missing or invalid credentials

## H2 Database Console

While the application is running, access:

```text
http://localhost:8085/h2-console
```

Use the following settings:

```text
JDBC URL: jdbc:h2:mem:newtodolist
Username: admin
Password: admin
```

Because the database is stored in memory, its data is cleared when the application process stops.

## Current Development Status

This is a learning project and is still under development. At the current stage, the API implements user registration and task creation.

Possible next steps include:

* List tasks belonging to the authenticated user
* Update existing tasks
* Delete tasks
* Add DTOs and request validation
* Improve exception handling
* Add automated tests
* Replace Basic Authentication with token-based authentication
* Use a persistent database such as PostgreSQL
* Add Swagger/OpenAPI documentation

## Author

Developed by [Saulo Sena](https://github.com/saulobdsena) while learning Java and Spring Boot.
