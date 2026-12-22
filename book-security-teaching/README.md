# Book REST API + Spring Security teaching project

This ZIP contains **two separate Maven projects**. Open only one project at a time in Eclipse/STS/IntelliJ.

## Which project should I teach?

| Project folder | Stack | Why it is included |
|---|---|---|
| `BookSecurity-Boot3-Security6` | Spring Boot 3.3.6 / Spring Security 6.x | Approx. two-year-old Boot 3 generation (November 2024) |
| `BookSecurity-Boot4-Security7` | Spring Boot 4.2.1 / Spring Security 7.x | Current Boot 4 generation |

The same Book entity, controller, service, repository and security concepts are used in both. The POM and Swagger dependency differ to match each Spring Boot generation. A single POM cannot safely target both generations.

## Requirements

- JDK 17 or newer
- Maven 3.6.3+ (Maven 3.9+ recommended)
- Internet access for Maven to download dependencies

## Run

1. Extract this ZIP.
2. Import the desired folder as **Existing Maven Project**.
3. Wait for Maven dependency downloads.
4. Run `BookSecurityApplication.java` as a Java application.
5. Open Swagger UI: http://localhost:8080/swagger-ui/index.html
6. H2 console: http://localhost:8080/h2-console

H2 console JDBC settings:
- JDBC URL: `jdbc:h2:mem:bookdb`
- User Name: `sa`
- Password: leave blank

## Demo credentials

- Username: `teacher`
- Password: `java123`

The password uses `{noop}` only to keep the first classroom demonstration simple. Do not use plaintext/no-op passwords in a real application.

## REST endpoints

| Method | URL | Purpose |
|---|---|---|
| POST | `/api/books` | Add a book |
| GET | `/api/books` | Get all books |
| GET | `/api/books/{bookId}` | Get a book by ID |

Sample POST JSON:

```json
{
  "name": "Effective Java",
  "description": "A practical guide to Java programming",
  "price": 650.00,
  "authorName": "Joshua Bloch"
}
```

## Security teaching notes

The configuration deliberately does **not** call `csrf.disable()`.

- `anyRequest().authenticated()` means every API request needs valid authentication.
- HTTP Basic is enabled for simple Postman/Swagger demonstrations.
- CSRF protection remains enabled by default.
- A GET request with valid Basic credentials should reach the controller.
- A POST request with valid Basic credentials but no CSRF token is expected to be rejected with **403 Forbidden**.
- A request without valid credentials is expected to be rejected with **401 Unauthorized**.
- Swagger and H2 console paths are permitted for classroom convenience. The H2 console path is excluded from CSRF only because it is a development console; the Book API is not excluded.

### Postman demonstration

1. Send `GET http://localhost:8080/api/books` with Basic Auth (`teacher` / `java123`). It should return `200 OK` and an empty JSON array initially.
2. Send `POST http://localhost:8080/api/books` with the same Basic Auth and the sample JSON, but without a CSRF token. It should return `403 Forbidden`.
3. Explain that authentication succeeded, but CSRF validation rejected the state-changing request because the token was missing.

This starter project intentionally focuses on the difference between authentication and CSRF. It does not add a CSRF-token issuing endpoint; you can add one as the next classroom exercise.

## Important version note

Spring Boot manages compatible Spring Framework, Spring Security, Spring Data JPA and Hibernate versions through its dependency management. Do not manually mix Spring Security versions between the two projects. Springdoc is pinned to a compatible major line for each Boot generation.
