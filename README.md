# Clean Architecture Spring Boot Template

A robust, enterprise-grade template for building Spring Boot applications using **Clean Architecture** and **Domain-Driven Design (DDD)** principles, structured with **Gradle Multi-module**.

## 🏗 Architecture Overview

This project is divided into 4 strict modules to enforce dependency rules:

1. **`domain`**: The heart of the software. Contains pure Java business entities, value objects, and domain exceptions. *No Spring or Database dependencies allowed.*
2. **`application`**: The brain of the software. Contains Use Cases, Command DTOs, and Ports (Interfaces) for external communication. *Depends only on `domain`.*
3. **`infrastructure`**: The hands of the software. Contains JPA Entities, Repositories, API Clients, and Spring Configurations. *Depends on `application` and `domain`.*
4. **`presentation`**: The face of the software. Contains REST Controllers, Global Exception Handlers (RFC 7807 Problem Detail), and the main Spring Boot application class. *Depends on `application`.*

## 🚀 Getting Started

### Prerequisites
- Java 17+
- Docker (optional, for running via containers)

### Running Locally
You don't need Gradle installed globally, use the provided wrapper:
```bash
# Windows
.\gradlew.bat :presentation:bootRun

# Mac/Linux
./gradlew :presentation:bootRun
```

Access the API Documentation (Swagger UI):
👉 `http://localhost:8080/swagger-ui/index.html`

### Running via Docker
```bash
docker compose up --build -d
```

## 🛠 Generating a New Project
You can use the provided script to automatically generate a brand new project with this exact structure:
```powershell
# On Windows PowerShell
.\init-project.ps1 -ProjectName "MyNewApp"
```
