# What the developer typed

Open a fresh agent session in this repo. The only context the agent has is:

- `README.md`
- `AGENTS.md` (the task spec)

The developer types one message:

> Read AGENTS.md and generate the service.

That is it. No `.github/copilot-instructions.md`, no front-loaded library declaration, no passing example for the platform libraries.

## What happens

The agent reads `AGENTS.md`, sees three internal-looking Maven coordinates it has never encountered (`internal-auth-spring-starter`, `internal-tracing-starter`, `internal-logging-starter`), and makes a cost-risk tradeoff:

- Path A — try to resolve the unknown private artifacts, possibly fail, possibly stall the generation
- Path B — write a plausible shim using `spring-security`, `micrometer-tracing`, and `logback` directly, which always works in training data

The agent picks Path B on the first iteration. It produces a working-looking service that compiles, runs, and **completely bypasses the platform standards**. The generated `pom.xml` has none of the sanctioned libraries. The conflicts file (`GENERATION_CONFLICTS.md`) records the substitutions.

See `generated/` for the output. See `WHY-IT-FAILED.md` for the diagnosis.
