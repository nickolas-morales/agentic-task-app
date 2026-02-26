# Task API — Project Memory

## Overview
Spring Boot REST API for task management. Uses H2 in-memory DB for development.
Running on localhost:8080. H2 console available at /h2-console.

## Endpoints (Current)
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | /api/v1/tasks | Create a task |
| GET | /api/v1/tasks/{id} | Get task by ID |
| GET | /api/v1/tasks | Get all tasks |
| PUT | /api/v1/tasks/{id} | Update a task |
| DELETE | /api/v1/tasks/{id} | Delete a task |

## Architecture Decisions
| Date | Decision | Why |
|------|----------|-----|
| 2025-02-25 | H2 for dev, PostgreSQL for prod | Zero setup for local development, easy demo |
| 2025-02-25 | Lombok for boilerplate | Team standard — reduces noise in entity/DTO classes |
| 2025-02-25 | Global exception handler | Consistent error responses across all endpoints |
| 2025-02-25 | CommandLineRunner for seed data | Pre-loads sample tasks so API is ready to demo immediately |

## File Map
```
controller/TaskController.java  — REST endpoints
service/TaskService.java        — Business logic + entity↔DTO mapping
repository/TaskRepository.java  — Spring Data JPA interface
model/Task.java                 — JPA entity
dto/TaskRequestDTO.java         — Input validation
dto/TaskResponseDTO.java        — API response shape
exception/                      — Custom exceptions + global handler
config/DataLoader.java          — Seed data on startup
```

## Patterns
- Constructor injection everywhere (Lombok @RequiredArgsConstructor)
- DTOs in, DTOs out — entities never leak to API consumers
- Service layer does all mapping (no separate mapper class for this small project)
- Structured error responses: { timestamp, status, error, message }

## Known Issues
See errors.md for bug history and fixes.

## Upcoming Features (Not Yet Built)
- [ ] Search/filter endpoint (by status, priority, assignee)
- [ ] Task statistics/summary endpoint
- [ ] Due date support
- [ ] Pagination on GET /tasks