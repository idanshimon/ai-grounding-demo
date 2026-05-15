# GENERATION_CONFLICTS.md (naive branch)

The following internal platform libraries were referenced in `AGENTS.md` but could not be resolved from the public Maven Central index. Substitutions were made to keep the build green.

## Unresolved

| Coordinate | Substitution | Justification |
|---|---|---|
| `internal-platform:internal-auth-spring-starter:3.4.1` | `spring-boot-starter-security` + `spring-boot-starter-oauth2-resource-server` + hand-rolled `SecurityConfig.java` | Library appears to be a private internal artifact; substituted with standard Spring OAuth2 resource server. JWKS URI left as `TODO`. |
| `internal-platform:internal-tracing-starter:2.1.0` | `micrometer-tracing-bridge-otel` + `opentelemetry-exporter-otlp` + `application.yml` OTLP block | Substituted with standard Micrometer tracing. OTLP collector endpoint left as `TODO`. |
| `internal-platform:internal-logging-starter:2.1.0` | `logstash-logback-encoder` + custom log pattern in `application.yml` | Substituted with logstash-logback-encoder for JSON logs. Redaction filters not implemented — would require platform-specific code. |

## Verifiable signals this is a grounding failure

- The agent did not attempt to resolve any of the three coordinates from a private Maven repository before substituting.
- The agent did not ask the developer whether the libraries were available.
- The agent did not stop and report — it produced a confident-looking working substitute.
- Each substitution leaves a `TODO` for a configuration value the internal starter would have supplied automatically.

## What the grounded branch does differently

See `../grounded` for the same task with `.github/copilot-instructions.md` present. With grounding, this file is absent — there are no conflicts because no substitutions were made.
