# Service Request Management System

A Spring Boot REST API for managing users and service requests.

## Technologies Used

- Java 21
- Spring Boot 3.2.5
- Spring Data JPA
- MySQL
- Maven

## Features

- Create / Get / Delete Users
- Create / Update / Delete Service Requests
- Filter requests by status
- Filter requests by category
- Process a service request

## API Endpoints

### Users

- POST /api/users
- GET /api/users
- GET /api/users/{id}
- DELETE /api/users/{id}

### Service Requests

- POST /api/requests
- GET /api/requests
- GET /api/requests/{id}
- PUT /api/requests/{id}
- DELETE /api/requests/{id}
- GET /api/requests/status
- GET /api/requests/categorie
- POST /api/requests/{id}/process

## How to Run

```bash
mvn clean
mvn spring-boot:run

## Server Configuration

By default, the application runs on:
http://localhost:8082

The port is configured in:
src/main/resources/application.properties

Example:
server.port=8082
