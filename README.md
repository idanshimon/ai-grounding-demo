# AI Grounding Demo — naive vs grounded

A side-by-side demo of the same code-generation task run two ways:

- Branch **`naive`** — the agent has only an `AGENTS.md` spec mentioning three internal platform libraries. With no front-loaded grounding, it makes a cost-risk tradeoff and **stubs the libraries out** with locally-invented equivalents from training-data patterns. Result: a working-looking service that ignores platform standards.
- Branch **`grounded`** — same spec, but a `.github/copilot-instructions.md` is present that declares the canonical platform libraries (coordinates, purpose, passing examples, an explicit do-not-substitute clause). The agent's prior is anchored. Result: a working service that uses the sanctioned libraries.

Both branches share the same `main` baseline (spec + empty skeleton). The only difference is the **grounding artifacts** present at session start.

## What this proves

When a coding agent encounters a private internal library name it has never seen, its first-iteration default is not to resolve and use it. It is to substitute a familiar open-source equivalent. This is not a permissions bug, a connectivity bug, or laziness. It is a planning / grounding behavior driven by an implicit cost-risk tradeoff: an unknown private artifact carries more uncertainty than writing a plausible shim from training data, so the safer-looking path wins on iteration one.

Front-loading the declaration — before any code-generation request — inverts the tradeoff and makes compliance the default.

## How to read this repo

1. Read `main`'s `AGENTS.md` — the task spec, identical for both runs.
2. Switch to `naive` — read `BEFORE.md` (what the developer typed), then look at `generated/` to see what came back. Read `WHY-IT-FAILED.md`.
3. Switch to `grounded` — read `BEFORE.md` (the prompt is unchanged), but notice `.github/copilot-instructions.md` is present. Look at `generated/` to see the corrected output. Read `WHY-IT-WORKED.md`.
4. The diff between the two `generated/` trees is the demo.

## Branches

| Branch | Grounding present? | Output |
|---|---|---|
| `main` | n/a (baseline) | spec only |
| `naive` | No | stubbed auth/tracing/logging |
| `grounded` | Yes | uses the sanctioned internal libraries correctly |

## Library names used here

The internal libraries referenced are illustrative placeholders (`internal-auth-spring-starter`, `internal-tracing-starter`, `internal-logging-starter`). The pattern generalizes to any organization-internal Spring Boot starter set that an agent has not seen in training.
