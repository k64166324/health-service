# Health Service — Instructions

**Overview:**
- Simple Spring Boot service exposing health and users endpoints.

**Prerequisites:**
- Java 17 (or compatible JDK) installed and `java` on PATH.
- Maven installed and `mvn` on PATH.

**Build:**

```bash
mvn -f health-service/pom.xml clean package
```

**Run (development):**

```bash
mvn -f health-service/pom.xml spring-boot:run
```

**Run (packaged):**

```bash
java -jar health-service/target/health-service-0.0.1-SNAPSHOT.jar
```

**Endpoints:**
- `GET /health` — returns JSON: `{"status":"ok"}`
- `GET /users` — returns JSON array of users, e.g. `[{"id":1,"name":"Vijai"},{"id":2,"name":"Mani"}]`
- `GET /users/{id}` — returns a single user or an error
  - If `id` is not numeric → HTTP 400, JSON `{ "status":"error", "message":"id must be a number" }`
  - If not found → HTTP 404, JSON `{ "status":"error", "message":"user not found" }`

**Logging:**
- Requests are logged as: `[METHOD] /path - ControllerName` (example: `[GET] /health - HealthController`).

**Example curl commands:**

```bash
# Get health
curl -sS http://localhost:8080/health

# Get all users
curl -sS http://localhost:8080/users

# Get user by id (valid)
curl -sS http://localhost:8080/users/1

# Get user by id (invalid id)
curl -sS -i http://localhost:8080/users/abc
```

**Error format:**
- All errors return JSON with `status` and `message` fields, e.g.

```json
{ "status": "error", "message": "user not found" }
```

**Where to look / modify:**
- Main app: `src/main/java/com/example/health/HealthApplication.java`
- Health endpoint: `src/main/java/com/example/health/HealthController.java`
- Users endpoints: `src/main/java/com/example/health/UsersController.java`
- Request logging filter: `src/main/java/com/example/health/RequestLoggingFilter.java`
- Global error handler: `src/main/java/com/example/health/GlobalExceptionHandler.java`

**Notes:**
- The users list is an in-memory array defined in `UsersController`; modify that list to change data.
- No database or external dependencies are required.
