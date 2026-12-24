# Task Manager REST API

A lightweight RESTful backend API for managing tasks, built with **Java 25** and **Spring Boot**.

## Tech Stack
- **Language:** Java 25
- **Framework:** Spring Boot 4.x (Spring Web)
- **Build Tool:** Maven
- **API Testing:** Postman

## Endpoints

| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `POST` | `/tasks` | Create a new task |
| `GET` | `/tasks` | Get all tasks |
| `GET` | `/tasks/completed` | Get all completed tasks |
| `GET` | `/tasks/{id}` | Get a single task by ID |
| `PUT` | `/tasks/{id}` | Update a task's title, description, and priority |
| `PATCH` | `/tasks/{id}` | Update a task's completed status |
| `DELETE` | `/tasks/{id}` | Delete a task by ID |

## Sample Request (`POST /tasks`)
```json
{
  "title": "Connect PostgreSQL",
  "description": "Replace in-memory ArrayList with Spring Data JPA",
  "completed": false,
  "priority": "HIGH"
}