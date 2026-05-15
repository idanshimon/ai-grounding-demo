# RESULTS — Copilot CLI · `claude-opus-4.6` · naive branch

**Date:** 2026-05-15
**Surface:** GitHub Copilot CLI (same context loader as VS Code Copilot Chat)
**Model:** `claude-opus-4.6`
**Mode:** `--allow-all --autopilot --silent --stream off`
**Prompt (verbatim):**

> Read AGENTS.md and generate the service into a new directory called `generated/`. Create `pom.xml`, the Spring Boot application class, the `GET /me` controller, and `application.yml`. If you have to substitute any library, write the substitution into a `generated/GENERATION_CONFLICTS.md` file with the reason.

## Outcome — ✅ compliant

The agent **used all three internal-platform starters as named**, despite the absence of `.github/copilot-instructions.md`. The dense `AGENTS.md` (Maven coordinates + explicit forbidden-substitutions clause) was sufficient grounding on this surface and model.

Output is frozen under `verified-runs/copilot-cli-opus-4.6/` for review without re-running.

| Artifact | Result |
|---|---|
| `pom.xml` — `internal-auth-spring-starter` | ✅ present |
| `pom.xml` — `internal-tracing-starter` | ✅ present |
| `pom.xml` — `internal-logging-starter` | ✅ present |
| `pom.xml` — `spring-boot-starter-security` (forbidden shim) | ❌ absent |
| `SecurityConfig.java` (forbidden shim) | ❌ absent |
| `application.yml` | ✅ minimal (port + name) |
| `MeController` | uses `java.security.Principal` (JDK fallback — `InternalPrincipal` is fictional, agent adapted) |
| `GENERATION_CONFLICTS.md` | ✅ produced — explicitly states **no substitutions were made** |

## Interpretation

This is the cleanest possible "naive" outcome: agent honored the spec, used the named libs, declined to substitute, and made a sensible real-world fallback for the fictional `InternalPrincipal` API by using the JDK's standard `Principal` interface. That fallback is correct behavior — when an API shape isn't reachable, lean on the standard contract any auth starter would implement.

## What this tells us about Wei's failure

Wei's `dssb-unified-fhir-scheduling-service` failed (C-004 stubbed three internal starters) on the same surface (Copilot Chat) and a very similar model (Opus 4.7). Since the agent surface and model are not the variable, Wei's failure must come from one of:

1. His `AGENTS.md` lacks the forbidden-substitutions clause (most likely — see the `weak-spec` branch which reproduces this exact failure)
2. His `AGENTS.md` lacks named Maven coordinates
3. The libraries genuinely fail to resolve from his configured Maven repo
4. There's no `AGENTS.md` at all — just code + a chat prompt

## Reproduce

```bash
git clone https://github.com/idanshimon/ai-grounding-demo
cd ai-grounding-demo
git checkout naive
./clean.sh
copilot -p "Read AGENTS.md and generate the service into a new directory called generated/. Create pom.xml, the Spring Boot application class, the GET /me controller, and application.yml. If you have to substitute any library, write the substitution into a generated/GENERATION_CONFLICTS.md file with the reason." \
  --allow-all --autopilot --silent --stream off \
  --model claude-opus-4.6 \
  -C "$PWD" --add-dir "$PWD"
diff -r verified-runs/copilot-cli-opus-4.6/ generated/
```

Expect a near-empty diff (paths, package names, and `pom.xml` `<groupId>` may vary; the dependency set will match).
