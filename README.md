# OdontoGama Auth Service
Handles login and user accounts for OdontoGama, a scheduling system for dental clinics. It stores admins and professionals (dentists) and issues the JWT the other services use to know who is calling.

## Tech
- Java 21, Spring Boot 4
- Spring Security with JWT (jjwt)
- Spring Data JPA, PostgreSQL, Flyway
- MapStruct, Lombok, Bean Validation
- JUnit 5, Mockito, MockMvc
- GitHub Actions for CI

## Running locally
You need Java 21 and a PostgreSQL database called `odontogama_auth` on `localhost:5432` (user `postgres`). Flyway creates the tables on startup.

Set these environment variables:

| Variable | What it is |
|---|---|
| `DB_PASSWORD` | password of the `postgres` user |
| `JWT_SECRET` | key used to sign tokens, at least 32 characters |
| `ADMIN_EMAIL` | email of the first admin, created on startup |
| `ADMIN_PASSWORD` | password of that admin |

Then run:

```
./gradlew bootRun
```

Tests don't need the database:

```
./gradlew test
```

## Endpoints
| Method | Path | Access |
|---|---|---|
| POST | `/auth/login` | public |
| POST | `/users` | ADMIN |
| GET | `/users` | ADMIN (paginated) |
| GET | `/users/email?email=` | ADMIN |
| GET | `/users/professionals` | any logged in user |
| GET | `/users/{id}` | the user or ADMIN |
| PUT | `/users/{id}` | the user or ADMIN |
| DELETE | `/users/{id}` | ADMIN |

Every route except login needs `Authorization: Bearer <token>`.

Errors share one format:

```json
{
  "timestamp": "2026-12-01T18:30:00Z",
  "status": 403,
  "code": "USER_007",
  "message": "access denied",
  "path": "/users"
}
```

## Design notes
- **Layers:** `domain`, `application`, `infrastructure`, `presentation`. The domain model doesn't know about JPA or HTTP, so business rules can be tested without Spring.
- **Stateless JWT:** no server session. The token carries the user id and role, so other services can trust it without calling this one.
- **Flyway + `ddl-auto=validate`:** schema changes only happen through versioned SQL files. Hibernate checks the tables but never changes them.
- **First admin on startup:** only an ADMIN can create users, so on startup the service creates an admin from env vars if that email isn't registered yet.
- **Security errors in the same format:** Spring Security blocks requests before the controller, so a custom `AccessDeniedHandler` writes the 403 body.

## What I'd improve next

- integration tests for the repository with a real database (Testcontainers)
- Docker Compose to run the service and the database with one command