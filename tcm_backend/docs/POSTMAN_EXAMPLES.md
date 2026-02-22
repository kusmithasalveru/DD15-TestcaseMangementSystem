# Postman / API Examples

Base URL: `http://localhost:8080`

---

## 1. Register

**POST** `/api/auth/register`

**Headers:** `Content-Type: application/json`

**Body (raw JSON):**
```json
{
  "username": "tester1",
  "password": "password123",
  "email": "tester1@tcm.io",
  "role": "TESTER"
}
```

**Sample response (201):**
```json
{
  "token": "eyJhbGciOiJIUzUxMiJ9...",
  "type": "Bearer",
  "id": 1,
  "username": "tester1",
  "email": "tester1@tcm.io",
  "role": "TESTER"
}
```

---

## 2. Login

**POST** `/api/auth/login`

**Body:**
```json
{
  "username": "tester1",
  "password": "password123"
}
```

**Sample response (200):**
```json
{
  "token": "eyJhbGciOiJIUzUxMiJ9...",
  "type": "Bearer",
  "id": 1,
  "username": "tester1",
  "email": "tester1@tcm.io",
  "role": "TESTER"
}
```

Copy `token` and use for protected endpoints: **Authorization** header = `Bearer <token>`.

---

## 3. Dashboard stats

**GET** `/api/dashboard/stats`

**Headers:** `Authorization: Bearer <token>`

**Sample response (200):**
```json
{
  "totalTestCases": 5,
  "passedCount": 2,
  "failedCount": 1,
  "pendingCount": 2,
  "recentExecutions": [
    {
      "id": 1,
      "testCaseId": 1,
      "testCaseTitle": "User Login",
      "executionStatus": "PASSED",
      "executedBy": "tester1",
      "executionDate": "2025-02-21T10:00:00Z",
      "notes": null
    }
  ]
}
```

---

## 4. Create test case

**POST** `/api/testcases`

**Headers:** `Authorization: Bearer <token>`, `Content-Type: application/json`

**Body:**
```json
{
  "title": "User Login with valid credentials",
  "module": "Authentication",
  "preconditions": "User is on login page",
  "steps": "Enter email and password, click Login",
  "expectedResult": "User is redirected to dashboard",
  "priority": "HIGH"
}
```

**Sample response (201):**
```json
{
  "id": 1,
  "title": "User Login with valid credentials",
  "module": "Authentication",
  "preconditions": "User is on login page",
  "steps": "Enter email and password, click Login",
  "expectedResult": "User is redirected to dashboard",
  "priority": "HIGH",
  "status": "PENDING",
  "createdAt": "2025-02-21T10:00:00Z",
  "updatedAt": "2025-02-21T10:00:00Z"
}
```

---

## 5. List test cases (with search and filter)

**GET** `/api/testcases?search=login&status=PENDING&page=0&size=20`

**Headers:** `Authorization: Bearer <token>`

**Sample response (200):** Paginated content with `content[]`, `totalElements`, `totalPages`, etc.

---

## 6. Run executions

**POST** `/api/executions/run`

**Headers:** `Authorization: Bearer <token>`, `Content-Type: application/json`

**Body:**
```json
{
  "testCaseIds": [1, 2, 3],
  "notes": "Regression run"
}
```

**Sample response (200):** Array of `ExecutionResponse` (id, testCaseId, testCaseTitle, executionStatus, executedBy, executionDate, notes).

---

## 7. Reports summary

**GET** `/api/reports/summary`

**Headers:** `Authorization: Bearer <token>`

**Sample response (200):**
```json
{
  "passRatePercent": 75.5,
  "failRatePercent": 24.5,
  "executionCount": 42,
  "lastFiveDaysSummary": [
    { "date": "2025-02-17", "passCount": 8, "failCount": 2 },
    { "date": "2025-02-18", "passCount": 10, "failCount": 1 }
  ]
}
```

---

## 8. AI Insights

**GET** `/api/ai-insights`

**Headers:** `Authorization: Bearer <token>`

**Sample response (200):**
```json
{
  "suggestedRegressionTests": [
    { "id": 1, "title": "User Login with valid credentials", "reason": "Core flow" }
  ],
  "riskAnalysis": [
    { "module": "Authentication", "score": 85, "level": "High" }
  ],
  "recommendations": [
    "Run full regression on Authentication module after last deploy."
  ]
}
```

---

## Error responses

- **400** Validation error: `{ "timestamp": "...", "status": 400, "message": "Validation failed", "errors": { "field": "message" } }`
- **401** Unauthorized: `{ "message": "Invalid username or password" }` or missing/invalid JWT
- **404** Not found: `{ "message": "TestCase not found with id: 99" }`
