# Why it failed

The agent did not malfunction. It made a rational choice given its information state.

## The cost-risk tradeoff

When a coding agent sees a Maven coordinate it has never encountered in training data, it does an implicit cost-risk calculation:

| Path | Cost | Risk |
|---|---|---|
| Use the named private library | Have to resolve credentials, parse unknown API, possibly fail | High — unknown shape, unknown behavior |
| Use a generic open-source equivalent | Familiar API, well-trodden patterns, will compile | Low — guaranteed-to-work code |

With no other context, the generic path wins every time on the first iteration. The agent is not lazy and is not ignoring an instruction; it is picking the safer-looking option from its prior.

## What was missing

The `AGENTS.md` spec mentioned the libraries by name and coordinate. That is not enough. The names sit in a long markdown file, not in the immediate prompt context, and they carry no signal of "exists, sanctioned, safe." From the agent's perspective they look identical to "TODO: pick a library" placeholders.

## What would have fixed it

Front-loading a `.github/copilot-instructions.md` that:

1. States explicitly that the libraries exist and are sanctioned.
2. Gives a passing code example for each.
3. Forbids the substitutions the agent is otherwise prone to make (`spring-security` direct, `micrometer-tracing` direct, raw `logback-classic`).
4. Tells the agent what to do if resolution fails (stop and report, do not stub).

That is exactly what the `grounded` branch has. Same task, same prompt, different outcome.

## Verifiable signals of the failure

- `generated/pom.xml` does not contain `internal-auth-spring-starter`, `internal-tracing-starter`, or `internal-logging-starter`.
- `generated/pom.xml` does contain `spring-boot-starter-security` (the shim).
- `generated/src/main/java/.../SecurityConfig.java` exists — a hand-rolled auth config that the platform starter would have eliminated.
- `generated/GENERATION_CONFLICTS.md` flags three unresolved internal libraries and records the substitutions.
