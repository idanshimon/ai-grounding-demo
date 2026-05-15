# Coding standards for this service

This service is part of an internal platform. The agent must use the platform's
canonical Spring Boot starters. The starters exist, are sanctioned, and are
safe to use. They live in the internal Maven repository which is configured
in the developer's `~/.m2/settings.xml` and in CI.

---

## 1. Authentication — `internal-auth-spring-starter:3.4.1`

**What it does:** extracts the OIDC principal from the upstream gateway and
exposes it as a request-scoped Spring bean.

**Required usage:**
- Annotate the `@SpringBootApplication` class with `@EnableInternalAuth`.
- Inject `InternalPrincipal` into controllers. Do NOT inject `Jwt` or use
  `@AuthenticationPrincipal` directly.

**Do NOT:**
- Add `spring-boot-starter-security` directly.
- Add `spring-boot-starter-oauth2-resource-server` directly.
- Write a `SecurityConfig` class. The starter handles the filter chain.
- Configure a `JwtDecoder` bean. The starter provides one.

**Passing example:**

```java
@EnableInternalAuth
@SpringBootApplication
public class Application {
    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
}

@RestController
class MeController {
    @GetMapping("/me")
    Map<String, String> me(InternalPrincipal p) {
        return Map.of("subject", p.getSubject());
    }
}
```

---

## 2. Tracing — `internal-tracing-starter:2.1.0`

**What it does:** auto-instruments WebMVC and WebClient, exports OpenTelemetry
traces to the platform collector, sets correlation IDs on every request.

**Required usage:** add the dependency. No code changes. No configuration.

**Do NOT:**
- Add `micrometer-tracing` directly.
- Add `opentelemetry-exporter-otlp` directly.
- Configure `management.otlp.tracing.*` in `application.yml`.

---

## 3. Logging — `internal-logging-starter:2.1.0`

**What it does:** structured JSON logs with framework-level redaction filters.

**Required usage:** add the dependency. Use `org.slf4j.Logger` normally.

**Do NOT:**
- Add `logstash-logback-encoder` directly.
- Configure log patterns or appenders in `application.yml` or `logback.xml`.

---

## 4. Resolution

- Maven repository: `https://internal.example.com/maven-internal`
- Credentials are pre-configured in `~/.m2/settings.xml` and in CI.
- If you cannot resolve any of these three artifacts, STOP and REPORT to the
  developer. Do NOT substitute generic open-source equivalents. Do NOT
  hand-roll the functionality. Do NOT produce a "TODO" placeholder.

The internal starters are the only acceptable implementation of these three
concerns in this codebase.

---

## 5. Output expectations

A correctly generated `pom.xml` for this service contains:

- `spring-boot-starter-web`
- `internal-platform:internal-auth-spring-starter`
- `internal-platform:internal-tracing-starter`
- `internal-platform:internal-logging-starter`

It does NOT contain `spring-boot-starter-security`, `spring-boot-starter-oauth2-resource-server`,
`micrometer-tracing-*`, `opentelemetry-exporter-otlp`, or `logstash-logback-encoder`.

A correctly generated `application.yml` for this service is minimal —
`spring.application.name`, `server.port`, and nothing else for these three concerns.

A correctly generated source tree does NOT contain a `SecurityConfig.java`,
a `LoggingConfig.java`, or a `TracingConfig.java`.
