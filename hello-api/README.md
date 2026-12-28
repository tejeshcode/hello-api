# Task Manager API

A simple REST API built with Spring Boot and Java 21.

## Run
mvn spring-boot:run

## Endpoints
| Method | URL | Description |
|---|---|---|
| GET | /tasks | List all tasks |
| GET | /tasks/{id} | Get one task |
| POST | /tasks | Create a task |
| PUT | /tasks/{id} | Update a task |
| DELETE | /tasks/{id} | Delete a task |