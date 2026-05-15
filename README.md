# AI Grounding Demo — naive vs grounded

A side-by-side demo of the same code-generation task run two ways:

- Branch **`naive`** — the agent has only an `AGENTS.md` spec and a passing reference to internal libraries. It treats the libs as suggestions, makes a cost-risk tradeoff, and **stubs them out** with locally-invented equivalents. Result: a working-looking service that ignores platform standards.
- Branch **`grounded`** — same spec, but with a front-loaded `.github/copilot-instructions.md` declaring the canonical platform libraries (coordinates, purpose, passing examples, explicit do-not-substitute clause). The agent's prior is anchored. Result: a working service that uses the sanctioned libs.

Both branches share the same `main` baseline (spec + empty service skeleton). The difference is purely the **grounding artifacts** present at session start.

## What this proves

The agent's first-iteration failure to use private internal libraries is **not** a permissions problem, a connectivity problem, or laziness. It is a planning / grounding problem driven by a cost-risk tradeoff: an unknown private artifact carries more uncertainty than writing a plausible shim from training data. Front-loading the declaration before any generation request inverts the tradeoff and makes compliance the default path.

## How to read this repo

1. Read `main`'s `AGENTS.md` — the task spec, identical for both runs.
2. Switch to `naive` — read `BEFORE.md` (what the developer typed), then look at `generated/` to see what came back. Read `WHY-IT-FAILED.md`.
3. Switch to `grounded` — read `BEFORE.md` (the prompt is unchanged), but notice `.github/copilot-instructions.md` is present. Look at `generated/` to see the corrected output. Read `WHY-IT-WORKED.md`.
4. The diff between the two `generated/` trees is the demo.

## Branches

| Branch | Grounding present? | Output |
|---|---|---|
| `main` | n/a (baseline) | spec only |
| `naive` | No | stubbed auth/tracing/logging, C-004-style conflict |
| `grounded` | Yes | uses `ascensionid-spring-sdk-web`, `ascension-tracing-starter`, `ascension-logging-starter` correctly |

## Provenance

Built as a teaching artifact for the GMDx agentic SDLC pilot. The failure pattern shown in `naive` is a real one observed during live code-gen against an internal Spring platform. Names of internal libraries are illustrative.
