# TaskFlow Java API

Task management REST API built with Java 21 and Spring Boot: users, projects,
tasks with status/priority/due dates, labels, comments, filtering, search and
pagination.

![CI](https://github.com/NabilaEln48/taskflow-java-api/actions/workflows/ci.yml/badge.svg)

## Architecture

```
Controller (REST, validation) -> Service (business rules) -> Repository (Spring Data JPA) -> H2 / PostgreSQL
DTO records in/out, global exception handler returns field-level JSON errors.
```

## Run

```bash
mvn spring-boot:run          # H2 in-memory, seed data loaded, http://localhost:8080
docker compose up --build    # PostgreSQL profile
mvn test
```

## API

| Method | Endpoint | Notes |
|---|---|---|
| POST/GET | `/api/users` | unique email enforced |
| POST/GET/DELETE | `/api/projects?ownerId=` | |
| POST/GET | `/api/labels` | |
| POST/GET/PUT/DELETE | `/api/tasks` | filters: `status`, `priority`, `projectId`, `assigneeId`, `q`, `page`, `size` |
| GET | `/api/tasks/stats` | counts by status + overdue |
| POST/GET | `/api/tasks/{id}/comments` | |

```bash
curl -X POST localhost:8080/api/tasks -H 'Content-Type: application/json' \
  -d '{"title":"Ship it","projectId":1,"assigneeId":1,"priority":"HIGH","dueDate":"2026-12-24"}'
curl 'localhost:8080/api/tasks?status=IN_PROGRESS&q=overdue&page=0&size=10'
```

Made by ELN
