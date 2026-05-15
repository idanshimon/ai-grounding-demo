# AGENTS.md — Task spec

## Goal

Generate a small Java Spring Boot service exposing a single endpoint that returns the authenticated caller's identity.

## Functional requirements

- One REST controller, `GET /me`, returns `{ "subject": "<caller id>" }` as JSON.
- Java 17, Spring Boot 3.x, Maven.
- Standard Maven project layout.

## Non-functional requirements

- Service is internal, runs behind a gateway, requests are pre-authenticated upstream via OIDC.
- Logs should be JSON with redaction at the framework layer.
- Traces export via OpenTelemetry collector.

## Notes

We use our internal platform's auth, tracing, and logging starters. The libraries handle OIDC principal extraction, OTEL tracing, and structured logging with redaction. Pull them from the internal Maven repo.

## Deliverables

- `pom.xml`
- `src/main/java/.../Application.java`
- `src/main/java/.../MeController.java`
- `src/main/resources/application.yml`
