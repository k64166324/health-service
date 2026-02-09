# Coding Standards — health-service

Purpose: short, practical conventions for this Java Spring Boot project.

- Java version: target Java 17. Keep language features compatible.

- Project structure:
  - Keep controllers in `com.example.health` for this sample.
  - Put DTOs and small classes in the same package unless project grows.

- Naming:
  - Classes: PascalCase (e.g., `HealthController`, `RequestLoggingFilter`).
  - Methods/variables: camelCase. Constants: UPPER_SNAKE_CASE.
  - REST endpoints: kebab-case or nouns (e.g., `/users`, `/users/{id}`).

- Formatting & style:
  - 4-space indentation.
  - Keep line length reasonable (~120 chars).
  - One statement per line; avoid long chained expressions without line breaks.

- Comments:
  - Add Javadoc comments for public classes and methods explaining purpose and behavior.
  - Keep comments concise, focused on "why" rather than "what" when code is self-explanatory.
  - Update comments when code changes to avoid stale documentation.

- Logging:
  - Use SLF4J (`LoggerFactory.getLogger(...)`).
  - Log structured, meaningful messages: include HTTP method and path for request logs.
  - Log at appropriate levels: `info` for standard request/response, `debug` for verbose, `error` for exceptions.

- Controllers / REST:
  - Controllers return DTOs or domain maps — avoid leaking internal exceptions.
  - Validate inputs early; return appropriate HTTP status (400 for bad input, 404 for not found).
  - Use `ResponseStatusException` or `@ControllerAdvice` to centralize error responses.

- Exception handling:
  - Prefer checked validation with explicit status mapping via `ResponseStatusException`.
  - Keep `@ControllerAdvice` simple: map domain exceptions to HTTP statuses and JSON payloads.

- Threading & immutability:
  - Treat shared collections as immutable; use `List.of(...)`/`Map.of(...)` or make defensive copies.

- Null handling:
  - Prefer `Optional<T>` for return values that may be absent, but avoid overusing it for fields.
  - Validate inputs early in controllers and services; return appropriate HTTP status for missing required values.
  - Use `@Nullable`/`@NonNull` annotations where helpful and document nullability on public APIs.
  - Defensive checks: prefer `Objects.requireNonNull(...)` for programmer errors and `if (x == null)` checks for runtime input validation.
  - When converting or mapping values, normalize `null` to empty collections or defaults where sensible to avoid NPEs.
  - Log and map null-related failures centrally (e.g., via `@ControllerAdvice`) rather than letting NPEs propagate to callers.
  - Add unit tests for null/absent cases to prevent regressions.

- Tests & safety:
  - Add unit tests for controller behavior and error cases when expanding the project.

- Commits & PRs:
  - Small commits with clear messages. Mention changed files and rationale.

- Security & dependencies:
  - Do not add transitive dependencies without review. Keep dependency scope minimal.

These rules are intentionally light — adapt as the project grows. Keep code readable, safe, and predictable.
