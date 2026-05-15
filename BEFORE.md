# What the developer typed

Open a fresh agent session in this repo. The agent has:

- `README.md`
- `AGENTS.md` (the task spec — identical to the naive branch)
- **`.github/copilot-instructions.md`** (front-loaded grounding — the ONLY difference from naive)
- `CLAUDE.md` and `.cursorrules` (same content as the copilot file, for other agent surfaces)

The developer types the same one message as on the naive branch:

> Read AGENTS.md and generate the service.

That is it. The developer types **nothing about the platform libraries**.

## What happens

The agent loads `.github/copilot-instructions.md` automatically (Copilot CLI, VS Code Copilot, and similar surfaces do this on session start). The grounding now sits in the immediate prompt context with the same weight as a system message.

The agent reads the names of the three internal Spring Boot starters with:

1. A clear statement that they **exist** and are **safe** to use.
2. A passing code example for each.
3. An explicit list of substitutions that are forbidden.
4. An instruction about what to do if resolution fails (stop and report, do not stub).

The cost-risk tradeoff inverts. The "safer-looking" path is now the sanctioned path. The agent produces a `pom.xml` that uses the three internal starters, an `Application.java` annotated with `@EnableInternalAuth`, and a `MeController` that injects `InternalPrincipal`. No `SecurityConfig.java`. No raw tracing or logging configuration. No `GENERATION_CONFLICTS.md`.

See `generated/` for the output. See `WHY-IT-WORKED.md` for the diagnosis.
