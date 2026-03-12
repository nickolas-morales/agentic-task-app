# Task API — Agentic AI Reference Repo

A **Spring Boot REST API** for task management, and a **sample repository** demonstrating how to configure your codebase for agentic AI development with [Cursor](https://cursor.com).

Use this repo as a **reference template** when setting up your own projects for AI-assisted development. It includes curated rules, project memory, error logs, and specialized agents that help Cursor understand your architecture, follow your conventions, and avoid past mistakes.

---

## What This Project Is

A minimal but production-style task management API built with:

- **Stack:** Java 17, Spring Boot 3.2, Spring Data JPA, H2 (dev), PostgreSQL (prod)
- **Architecture:** Layered (Controller → Service → Repository)
- **Features:** CRUD operations, validation, global exception handling, seed data

| Endpoint | Method | Description |
|----------|--------|-------------|
| `/api/v1/tasks` | POST | Create a task |
| `/api/v1/tasks/{id}` | GET | Get task by ID |
| `/api/v1/tasks` | GET | Get all tasks |
| `/api/v1/tasks/{id}` | PUT | Update a task |
| `/api/v1/tasks/{id}` | DELETE | Delete a task |

**Quick start:** `./mvnw spring-boot:run` → API at `http://localhost:8080`, H2 console at `/h2-console`.

---

## How to Use This as a Reference for Cursor Setup

This repo shows how to structure project files so that Cursor (and other agentic AI tools) can:

1. **Follow your coding standards** — via rules files  
2. **Remember your architecture** — via project memory  
3. **Learn from past bugs** — via an error log  
4. **Invoke specialized agents** — via `.cursor/agents`

Copy and adapt the configuration below to your own repositories.

---

## Cursor Configuration Files

### `.cursorrules` — Coding Standards & AI Directives

Location: **project root**

Cursor reads this file before every interaction. It encodes:

- **Project context** — stack, architecture, conventions
- **Architecture rules** — controllers handle HTTP only, services hold business logic, etc.
- **Naming conventions** — classes, methods, REST endpoints, DTOs, tests
- **AI directives** — e.g., “check errors.md before fixing bugs,” “use DTOs, never expose entities”

Use it to define how AI should write code for *this specific project*. Without it, models fall back to generic patterns that may not match your style.

**Adapt for your repo:** Replace project-specific details (e.g., Spring Boot patterns) with your stack and conventions.

---

### `AGENTS.md` — Project Memory

Location: **project root**

A human- and AI-readable “memory” file that Cursor (and rules) reference to understand:

- **Current state** — endpoints, file map, architecture decisions
- **Patterns** — how the codebase is organized and why
- **Upcoming work** — features not yet built
- **Known issues** — pointer to `errors.md`

Keeps the AI aware of the actual API surface and architecture instead of guessing. Update it when you add endpoints or change decisions.

**Adapt for your repo:** Maintain an endpoint table, file map, and a short list of decisions. Link to your error log.

---

### `errors.md` — Error Memory Log

Location: **project root**

A living log of bugs and fixes. Each entry typically includes:

- **Symptom** — what the user saw
- **Root cause** — why it happened
- **Fix** — what was done
- **Files touched** — where the change was made
- **Pattern** — reusable lesson for future code

`.cursorrules` instructs the AI to search this file before fixing bugs and add new entries after fixes. This reduces repeated mistakes and keeps patterns consistent.

**Adapt for your repo:** Add entries whenever you fix non-trivial bugs. Use the same structure so agents can parse and apply the patterns.

---

### `.cursor/agents/` — Specialized Agents

Location: **`.cursor/agents/`**

Predefined agent profiles that handle specific tasks:

| Agent | File | Purpose |
|-------|------|---------|
| **doc-writer** | `doc-writer.md` | Generate/update API documentation (endpoints, examples, curl) |
| **test-writer** | `test-writer.md` | Write JUnit 5 + Mockito unit tests with project conventions |



**How to use:** In Cursor, reference an agent with `@agents/doc-writer.md` or `@agents/test-writer.md`, then point it at the file or area to work on. The agent’s frontmatter and instructions define its behavior.

**Adapt for your repo:** Add agents for common workflows (e.g., API docs, tests, migrations, deployment). Each agent can enforce project-specific rules and formats.

---

## Suggested Setup for Your Own Repo

1. **Create `.cursorrules`**  
   - Describe your stack, architecture, naming, and conventions  
   - Add AI directives (e.g., “always use X,” “never do Y,” “check errors.md before fixing bugs”)

2. **Create `AGENTS.md`**  
   - Document current endpoints/APIs, file map, decisions, and upcoming work  
   - Link to `errors.md`

3. **Create `errors.md`**  
   - Use a consistent format (symptom, root cause, fix, pattern)  
   - Log non-trivial bugs and their lessons

4. **Add `.cursor/agents/`**  
   - Add specialized agents for repeatable tasks  
   - Use frontmatter (`name`, `model`, `description`) and clear instructions  
   - Refer back to `.cursorrules` and `AGENTS.md` so agents stay aligned with the project

---

## License

Check the root of this repository for license information.
