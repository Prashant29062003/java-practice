---
type: capstone-project
status: planning # options: planning | building | deployed
github_repo: ""
live_demo_url: ""
start_date: {{date}}
tags:
  - java-capstone
  - spring-boot
  - spring-ai
---

> [!nav] Navigation
> ⬅ [[JAVA|Return to Master Roadmap]]

# {{title}}

> [!info] Resume Elevator Pitch
> **Problem:** (1 sentence on what real-world workflow bottleneck this solves)
> **Solution:** (1 sentence on how Spring Boot + Spring AI solves it at scale)

---

## 1. System Architecture (Mermaid)

```mermaid
flowchart LR
    Client[Client / Webhook / CLI] --> Gateway[Spring Boot API Layer]
    Gateway --> Auth[Spring Security / JWT]
    Auth --> Orchestrator[Spring AI Agent / Tool Router]
    Orchestrator --> LLM[LLM Provider API]
    Orchestrator --> Tools[Custom Java @Tool Beans / MCP]
    Orchestrator --> DB[(PostgreSQL + Vector Store)]
    Orchestrator --> Cache[(Redis)]
```

---

## 2. Core Tech Stack
- **Backend:** Java 21+, Spring Boot 3.x, Spring Security (JWT)
- **AI & Agents:** Spring AI (`ChatClient`, Structured Outputs, `@Tool` calling, MCP)
- **Persistence & Messaging:** PostgreSQL, Flyway, Redis / Kafka
- **DevOps:** Docker, Docker Compose, GitHub Actions CI/CD, AWS

---

## 3. Build Milestones (Ship Incrementally)
- [ ] **Phase 1 — Core Skeleton:** Spring Boot project initialized, PostgreSQL + Flyway schema ready, health endpoint working.
- [ ] **Phase 2 — Domain & Auth:** Core entities, JPA repositories, DTO validation, and JWT security configured.
- [ ] **Phase 3 — AI & Agentic Loop:** Spring AI `ChatClient` integrated with structured JSON outputs, tool calling, and memory/guardrails.
- [ ] **Phase 4 — Containerize & Deploy:** Multi-stage `Dockerfile` + `docker-compose.yml` tested locally and deployed to AWS.
- [ ] **Phase 5 — Resume Polish:** Architecture diagram, curl/API examples, and demo GIF/video added to GitHub `README.md`.

---

## 4. API Endpoints & Tool Contracts
| Method | Endpoint / Tool | Purpose | Auth Required |
| :--- | :--- | :--- | :--- |
| `POST` | `/api/v1/...` | | Yes |
| `GET` | `/api/v1/...` | | Yes |

---

## 5. Engineering Decisions & Trade-offs (Interview Talking Points)
- **Why this architecture?** 
- **Biggest production bottleneck solved:** (e.g., handling LLM latency with async queues / Redis rate limiting / token cost caps)