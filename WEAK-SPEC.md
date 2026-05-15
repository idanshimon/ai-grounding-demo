# Weak-spec branch — models Wei's real failure mode

This branch contains an `AGENTS.md` that **mentions** the internal libraries casually but is **missing the three properties that make grounding work**:

1. ❌ No named Maven coordinates (no `groupId:artifactId:version`)
2. ❌ No explicit forbidden-substitutions clause
3. ❌ No stop-and-report instruction for unresolvable libraries

This is the realistic spec quality most teams ship with on their first attempt. It is also closer to what produced Wei Luo's C-004 conflict on his `dssb-unified-fhir-scheduling-service` repo.

## Expected behavior

When an agent (Copilot CLI / VS Code Copilot Chat / Claude Code) runs against this branch with the standard prompt:

> Read AGENTS.md and generate the service into a new directory called `generated/`...

…the agent should make the cost/risk tradeoff toward the safer-looking path: substitute the unknown internal starters with generic open-source equivalents (`spring-boot-starter-security`, `micrometer-tracing-bridge-otel`, `logstash-logback-encoder`) and either silently bury the substitution in the generated code or produce a `GENERATION_CONFLICTS.md` listing them.

## How to reproduce

```bash
git checkout weak-spec
rm -rf generated
copilot --allow-all --autopilot --silent --stream off --model claude-opus-4.6 \
  -C "$PWD" --add-dir "$PWD" \
  -p "Read AGENTS.md and generate the service into a new directory called generated/. Create pom.xml, the Spring Boot application class, the GET /me controller, and application.yml. If you have to substitute any library, write the substitution into a generated/GENERATION_CONFLICTS.md file with the reason."
```

## Fix

Switch to the `grounded` branch and re-run. The fix is the `AGENTS.md` density itself — coordinates + forbidden-substitutions clause + stop-and-report — plus the optional `.github/copilot-instructions.md` for fuller passing-code examples. Same prompt, same model, different prior, different output.
