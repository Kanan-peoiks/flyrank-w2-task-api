# Task API (In-Memory CRUD REST API)

A lightweight To-Do list REST API built with **Java** and **Spring Boot**, featuring in-memory storage, boundary input validation, standard HTTP status codes, and interactive **Swagger UI** documentation.

## Tech Stack

- **Language:** Java 21 (compatible with Java 17+)
- **Framework:** Spring Boot (Spring Web)
- **Build Tool:** Gradle
- **Documentation:** Springdoc OpenAPI / Swagger UI

## How to Run

1. Clone the repository:
   ```bash
   git clone https://github.com/Kanan-peoiks/flyrank-w2-task-api.git
   cd <flyrank-w2-task-api>
   ```

2. Start the server with a single command:
    - **Windows (PowerShell / CMD):**
      ```bash
      .\gradlew.bat bootRun
      ```
    - **Linux / macOS:**
      ```bash
      ./gradlew bootRun
      ```

The server starts on `http://localhost:8080`.

> **Note:** Data is stored in memory only (no database). All created, updated, or deleted tasks reset to the 3 initial example tasks when the server restarts.

## API Endpoints

| Method | Path | Description | Success Code | Error Codes |
|---|---|---|---|---|
| `GET` | `/` | Returns API metadata and available endpoints | `200 OK` | — |
| `GET` | `/health` | Health check endpoint | `200 OK` | — |
| `GET` | `/tasks` | List all tasks | `200 OK` | — |
| `GET` | `/tasks/{id}` | Get a single task by ID | `200 OK` | `404 Not Found` |
| `POST` | `/tasks` | Create a new task (`{"title": "..."}`) | `201 Created` | `400 Bad Request` |
| `PUT` | `/tasks/{id}` | Update a task's `title` and/or `done` status | `200 OK` | `400 Bad Request`, `404 Not Found` |
| `DELETE` | `/tasks/{id}` | Delete a task by ID | `204 No Content` | `404 Not Found` |

## Example `curl -i` Output

```http
$ curl.exe -i -X POST http://localhost:8080/tasks -H "Content-Type: application/json" -d "{\"title\":\"Finish W2 assignment\"}"

HTTP/1.1 201 
Content-Type: application/json
Transfer-Encoding: chunked
Date: Tue, 01 Dec 2026 14:00:00 GMT

{"id":4,"title":"Finish W2 assignment","done":false}
```

## Swagger UI (`/docs`)

Interactive API documentation is available at `http://localhost:8080/docs`. Below are the test screenshots for each endpoint using **"Try it out"**:

### 1. Root & Health (`GET /` & `GET /health`)
![Root and Health Endpoints](screenshots/img_1.png)

### 2. List All Tasks (`GET /tasks`)
![Get All Tasks](screenshots/img_6.png)

### 3. Get Single Task (`GET /tasks/{id}`)
![Get Task By ID](screenshots/img_2.png)

### 4. Create Task (`POST /tasks`)
![Create Task](screenshots/img_3.png)

### 5. Update Task (`PUT /tasks/{id}`)
![Update Task](screenshots/img_4.png)

### 6. Delete Task (`DELETE /tasks/{id}`)
![Delete Task](screenshots/img_5.png)
