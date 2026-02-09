# Health Service

A Spring Boot REST API service providing health checks and user management endpoints with comprehensive logging and error handling.

## Features

- ✅ Health check endpoint
- 👥 User management (GET all users, GET user by ID)
- 📝 Request logging with controller names
- 🛡️ Global error handling with JSON responses
- ✔️ Input validation (numeric IDs, null handling)
- 📚 Comprehensive Javadoc documentation

## Quick Start

### Prerequisites
- Java 17+
- Maven 3.6+

### Build
```bash
mvn clean package
```

### Run
```bash
mvn spring-boot:run
```

Or run the packaged JAR:
```bash
java -jar target/health-service-0.0.1-SNAPSHOT.jar
```

Server starts on: http://localhost:8080

## API Endpoints

### GET /health
Health check endpoint.

**Response:**
```json
{"status":"ok"}
```

### GET /users
Get all users from in-memory list.

**Response:**
```json
[
  {"id":1,"name":"Vijai"},
  {"id":2,"name":"Mani"}
]
```

**Error cases:**
- `404` - No users available

### GET /users/{id}
Get a specific user by numeric ID.

**Parameters:**
- `id` (path) - User ID (must be numeric)

**Response:**
```json
{"id":1,"name":"Vijai"}
```

**Error cases:**
- `400` - ID is not numeric
- `404` - User not found

## Project Structure

```
health-service/
├── src/main/java/com/example/health/
│   ├── HealthApplication.java          # Main entry point
│   ├── HealthController.java           # Health endpoint
│   ├── UsersController.java            # User endpoints
│   ├── RequestLoggingFilter.java       # Request logging
│   ├── GlobalExceptionHandler.java     # Error handling
│   └── ErrorResponse.java              # Error DTO
├── src/main/resources/
│   └── application.properties          # Config
├── pom.xml                             # Maven dependencies
├── CODE_STANDARDS.md                   # Coding guidelines
├── INSTRUCTIONS.md                     # Detailed instructions
└── CONTRIBUTING.md                     # Git workflow guide

Folder structure:

- health-service/
  - pom.xml
  - src/
    - main/
      - java/com/example/health/HealthApplication.java
      - java/com/example/health/HealthController.java
      - resources/application.properties

Commands:

- Build package:

```bash
mvn -f health-service/pom.xml clean package
```

## Documentation

- [INSTRUCTIONS.md](INSTRUCTIONS.md) - Detailed setup and usage
- [CODE_STANDARDS.md](CODE_STANDARDS.md) - Coding conventions
- [CONTRIBUTING.md](CONTRIBUTING.md) - Git workflow and contribution guide

## Contributing

See [CONTRIBUTING.md](CONTRIBUTING.md) for git workflow, branching strategy, and commit conventions.

## License

MIT
