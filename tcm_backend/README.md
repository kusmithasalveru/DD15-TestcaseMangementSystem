# TCM Backend — Test Case Management API

Spring Boot REST API for the Test Case Management platform.

## Tech Stack

- Java 17
- Spring Boot 3.2
- Spring Web, Spring Data JPA, Spring Security (JWT)
- MySQL 8
- Lombok, Maven

## Prerequisites

1. **MySQL** running on `localhost:3306`
2. Create database:
   ```sql
   CREATE DATABASE tcm;
   ```

## Configuration

`src/main/resources/application.properties`:

- Database: `jdbc:mysql://localhost:3306/tcm`
- Username: `root`
- Password: `Kuchu@123`
- Server port: `8080`
- JWT secret and expiration are set in the same file.

## Run

```bash
cd tcm_backend
mvn spring-boot:run
```

API base URL: `http://localhost:8080`

## API Endpoints

### Auth (no JWT required)

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/auth/register` | Register (body: username, password, email, role?) |
| POST | `/api/auth/login` | Login (body: username, password) → returns JWT |

### Protected (send header: `Authorization: Bearer <token>`)

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/dashboard/stats` | Dashboard stats (counts + recent executions) |
| POST | `/api/testcases` | Create test case |
| GET | `/api/testcases` | List test cases (?search=&status=&page=0&size=20) |
| GET | `/api/testcases/{id}` | Get one test case |
| PUT | `/api/testcases/{id}` | Update test case |
| DELETE | `/api/testcases/{id}` | Delete test case |
| POST | `/api/executions/run` | Run tests (body: testCaseIds[], notes?) |
| GET | `/api/executions/history` | Execution history (?limit=20) |
| GET | `/api/reports/summary` | Report summary (pass/fail rate, last 5 days) |
| GET | `/api/ai-insights` | AI insights (mock) |

## CORS

Allowed origin: `http://localhost:5173` (React frontend).

## Postman

See `docs/POSTMAN_EXAMPLES.md` for sample requests and responses.
