# Event-Driven User Registration (Spring Events Pub/Sub)

A Spring Boot application demonstrating an in-process **Event-Driven Architecture (Pub/Sub)** using Spring's `ApplicationEventPublisher` and `@EventListener`.

When a user registers via the REST API, the user is stored in memory and a `UserCreatedEvent` is published to decoupled listeners (`EmailService` and `AuditService`).

---

## Changes Overview

- **Dependencies ([`pom.xml`](pom.xml))**: Added `spring-boot-starter-web` and `lombok` (Java 17, Spring Boot `4.1.2`).
- **API Layer ([`UserController`](src/main/java/com/ayush/backendtraining/controller/UserController.java))**: Exposes `POST /api/user/register` accepting a [`UserDTO`](src/main/java/com/ayush/backendtraining/dto/UserDTO.java) (`name`, `email`) and returning the created [`User`](src/main/java/com/ayush/backendtraining/model/User.java).
- **Event & Publisher ([`UserCreatedEvent`](src/main/java/com/ayush/backendtraining/event/UserCreatedEvent.java), [`UserService`](src/main/java/com/ayush/backendtraining/service/UserService.java))**: Creates the user and publishes `UserCreatedEvent(createdUser, eventFiredAt)` via `ApplicationEventPublisher`.
- **Event Listeners / Subscribers**:
  - [`EmailService`](src/main/java/com/ayush/backendtraining/service/EmailService.java): Listens for `UserCreatedEvent` and prints `Registered user #<id>: <email>` to the console.
  - [`AuditService`](src/main/java/com/ayush/backendtraining/service/AuditService.java): Listens for `UserCreatedEvent` and prints `Registered user #<id> has been created at: <timestamp>` to the console.

---

## Prerequisites

- **Java 17** or higher
- No separate Maven installation is required (the project includes Maven Wrapper `mvnw` / `mvnw.cmd`).

---

## How to Run the Application

1. Clone or navigate to the repository root (`backendTraining`).
2. Start the Spring Boot server using the Maven Wrapper:

   **Windows (PowerShell / CMD):**
   ```powershell
   .\mvnw.cmd spring-boot:run
   ```

   **macOS / Linux:**
   ```bash
   ./mvnw spring-boot:run
   ```

3. The application starts on the default port **`8080`** (`http://localhost:8080`).

---

## How to Trigger the API

### Endpoint Details

- **Method:** `POST`
- **URL:** `http://localhost:8080/api/user/register`
- **Headers:** `Content-Type: application/json`
- **Request Body:**
  ```json
  {
    "name": "Ayush Gupta",
    "email": "ayush@example.com"
  }
  ```
- **Response (`200 OK`):**
  ```json
  {
    "id": 1,
    "name": "Ayush Gupta",
    "email": "ayush@example.com"
  }
  ```

### Option 1: Using cURL

**macOS / Linux / Git Bash:**
```bash
curl -X POST http://localhost:8080/api/user/register \
  -H "Content-Type: application/json" \
  -d '{"name": "Ayush Gupta", "email": "ayush@example.com"}'
```

**Windows (PowerShell):**
```powershell
curl.exe -X POST http://localhost:8080/api/user/register `
  -H "Content-Type: application/json" `
  -d '{\"name\": \"Ayush Gupta\", \"email\": \"ayush@example.com\"}'
```

### Option 2: Using Postman

1. Open **Postman** and click **Import** -> **Raw text**.
2. Paste the collection JSON below and import it:

```json
{
  "info": {
    "name": "Backend Training - User Registration",
    "schema": "https://schema.getpostman.com/json/collection/v2.1.0/collection.json"
  },
  "item": [
    {
      "name": "Register User",
      "request": {
        "method": "POST",
        "header": [
          {
            "key": "Content-Type",
            "value": "application/json"
          }
        ],
        "body": {
          "mode": "raw",
          "raw": "{\n  \"name\": \"Ayush Gupta\",\n  \"email\": \"ayush@example.com\"\n}"
        },
        "url": {
          "raw": "http://localhost:8080/api/user/register",
          "protocol": "http",
          "host": [
            "localhost"
          ],
          "port": "8080",
          "path": [
            "api",
            "user",
            "register"
          ]
        }
      }
    }
  ]
}
```

3. Select **Register User** and click **Send**.

---

## Verifying Event Execution

After sending a successful `POST /api/user/register` request, check the application console logs. Both `@EventListener` subscribers will log output similar to:

```text
Registered user #1: ayush@example.com
Registered user #1 has been created at: 2026-12-03T16:45:00.123456
```
