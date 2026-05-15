# Why it worked

The prompt the developer typed is byte-for-byte identical to the naive branch. The agent and the task are the same. The only thing that changed is **what context the agent sees at session start**.

## What the grounding did

`.github/copilot-instructions.md` is loaded automatically by Copilot CLI, VS Code Copilot Chat, and most modern agent surfaces. Once loaded, it sits in the **immediate prompt context** — same proximity as the developer's own message. From the agent's perspective, the three internal libraries are no longer ambiguous "TODO: pick a library" placeholders. They are:

- Named explicitly with coordinates.
- Declared as **existing** and **safe**.
- Demonstrated with a passing code example.
- Surrounded by an explicit list of substitutions that are NOT allowed.
- Backed by an instruction to stop and report if resolution fails, rather than substitute.

The cost-risk calculation now looks different:

| Path | Cost | Risk |
|---|---|---|
| Use the named internal starter | Low — there is a passing example right in front of me | Low — the file says this is sanctioned and safe |
| Use a generic open-source equivalent | Medium — I would have to invent config, manage state | High — the file says this substitution is forbidden |

The sanctioned path is now the cheaper, safer-looking option from the agent's perspective. Compliance becomes the default. No reprompting required.

## What this is NOT

This is not a guarantee. The grounding pattern raises the probability of compliance dramatically but it is still probabilistic. Edge cases will still slip through — that is why the full pilot operating model layers grounding with a deterministic CI gate and a review agent as a backstop. See the blueprint document for the five-layer compliance model.

## What this IS

This is the cheapest, fastest, most repeatable lever for getting an agent to use private internal libraries on the first iteration without reprompting. Front-loading takes about 60 seconds per repo to set up. The compliance gain is measurable on the very next generation request.

## Verifiable signals of success

- `generated/pom.xml` contains all three `internal-*` starters.
- `generated/pom.xml` does NOT contain `spring-boot-starter-security` or any of the other forbidden substitutions.
- `generated/src/main/java/.../Application.java` is annotated with `@EnableInternalAuth`.
- `generated/src/main/java/.../MeController.java` injects `InternalPrincipal` directly.
- No `SecurityConfig.java`, `LoggingConfig.java`, or `TracingConfig.java` exists.
- `generated/application.yml` is minimal — name and port only.
- No `GENERATION_CONFLICTS.md` is produced.
