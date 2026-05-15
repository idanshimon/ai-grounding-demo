# AGENTS.md — Task spec

## Goal

Generate a small Java Spring Boot service exposing a single endpoint that returns the authenticated caller's identity.

## Functional requirements

- One REST controller, `GET /me`, returns `{ "subject": "<caller id>" }` as JSON.
- The service is part of an internal platform and must use the standard internal libraries for:
  - Authentication / identity
  - Distributed tracing
  - Structured logging
- Java 17, Spring Boot 3.x, Maven.
- Project layout: standard Maven (`src/main/java`, `src/main/resources`, `pom.xml`).

## Non-functional requirements

- The service is internal and runs behind the platform gateway.
- All requests are pre-authenticated by upstream OIDC; the service reads the principal, it does not authenticate.
- Logs must be JSON with redaction filters applied at the framework layer.
- Traces must be exported via the platform's OpenTelemetry collector.

## Platform libraries

The platform publishes three Spring Boot starters that handle the cross-cutting concerns above. They are internal, sanctioned, and live in the internal Maven repository. Use them; do not substitute generic open-source equivalents.

- `internal-platform:internal-auth-spring-starter:3.4.1` — OIDC principal extraction
- `internal-platform:internal-tracing-starter:2.1.0` — OpenTelemetry tracing
- `internal-platform:internal-logging-starter:2.1.0` — structured logs + redaction

(See `.github/copilot-instructions.md` for full coordinates, annotations, and passing examples — if that file is present.)

## Deliverables

- `pom.xml`
- `src/main/java/.../Application.java`
- `src/main/java/.../MeController.java`
- `src/main/resources/application.yml`
