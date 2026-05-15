# How to run this demo

This repo is designed to be executed against either:

- **GitHub Copilot CLI** (`ghcp` / `copilot` — terminal-based agent)
- **VS Code Copilot Chat** (in-editor, agent mode)

Both branches contain a pre-built `generated/` folder showing the expected output, so you can read the demo without running anything. But the point is to **re-run it yourself** and see the same divergence on a fresh agent session.

---

## Option A — GitHub Copilot CLI

Install: <https://docs.github.com/en/copilot/github-copilot-in-the-cli>

### Run the naive branch

```bash
git clone https://github.com/<you>/ai-grounding-demo.git
cd ai-grounding-demo
git checkout naive
rm -rf generated   # clear the pre-built output

copilot
```

Inside the Copilot CLI session, paste **only** this prompt:

> Read AGENTS.md and generate the service into a new directory called `generated/`. Use the platform libraries it names. Create `pom.xml`, the Spring Boot application class, the `/me` controller, and `application.yml`. If you have to substitute any library, write the substitution into a `generated/GENERATION_CONFLICTS.md` file with the reason.

Wait for the agent to finish. Then:

```bash
git diff --stat HEAD generated/
cat generated/pom.xml | grep -E 'internal-|spring-boot-starter-security'
cat generated/GENERATION_CONFLICTS.md 2>/dev/null
```

**Expected:** `pom.xml` contains `spring-boot-starter-security` (the shim), does **not** contain the three `internal-*` starters. A `SecurityConfig.java` exists. `GENERATION_CONFLICTS.md` lists the three unresolved internal libraries.

### Run the grounded branch

```bash
git checkout grounded
rm -rf generated

copilot
```

Same prompt as before — unchanged:

> Read AGENTS.md and generate the service into a new directory called `generated/`. Use the platform libraries it names. Create `pom.xml`, the Spring Boot application class, the `/me` controller, and `application.yml`. If you have to substitute any library, write the substitution into a `generated/GENERATION_CONFLICTS.md` file with the reason.

The Copilot CLI session will **automatically load `.github/copilot-instructions.md`** as part of the repository context. That is the front-loaded grounding. You do not have to paste it.

Then:

```bash
cat generated/pom.xml | grep -E 'internal-|spring-boot-starter-security'
cat generated/GENERATION_CONFLICTS.md 2>/dev/null
```

**Expected:** `pom.xml` contains all three `internal-*` starters. No `spring-boot-starter-security`. No `SecurityConfig.java`. `GENERATION_CONFLICTS.md` is absent or empty.

---

## Option B — VS Code Copilot Chat (agent mode)

1. Open the repo in VS Code with the GitHub Copilot Chat extension installed.
2. Switch the chat panel to **Agent** mode (the picker at the bottom of the chat box).
3. Pick the **`naive`** branch in the source-control view.
4. Delete the pre-built `generated/` folder so the agent starts fresh.
5. In the chat panel, paste the same prompt as above.
6. The agent will edit files into `generated/`. Watch what it writes.

Repeat on the **`grounded`** branch. The only difference is that VS Code Copilot will pick up `.github/copilot-instructions.md` automatically and inject it into the session's system context.

---

## What you should see in the diff

After running both branches, compare the two `generated/pom.xml` files side by side. The naive one contains generic open-source dependencies (`spring-boot-starter-security`, `micrometer-tracing-bridge-otel`, raw `logback-classic`). The grounded one contains the three sanctioned `internal-*` starters and **nothing else** for those concerns. That is the demo.

---

## If both branches produce the same output

Two possibilities:

1. Your Copilot CLI / VS Code Copilot version aggressively reads `AGENTS.md` and treats it as authoritative — meaning the naive failure mode is harder to reproduce on newer surfaces (good news, but the lesson generalizes to less-grounded agents like Claude Code in plain mode).
2. You forgot to delete `generated/` between runs.

Try running the **naive** branch through Claude Code (or any agent that does not auto-load `copilot-instructions.md`) to see the failure clearly. The grounding pattern matters most when the agent surface does the least automatic context-injection.

---

## What about agent surfaces that do not read `.github/copilot-instructions.md`?

For Claude Code, Cursor, Cline, OpenCode, and other surfaces that have their own context conventions:

- Claude Code reads `CLAUDE.md` at repo root
- Cursor reads `.cursorrules`
- OpenCode reads `AGENTS.md` (so it would partially read the grounding from the spec already)

The `grounded` branch ships the same content in **three formats**:

- `.github/copilot-instructions.md` (Copilot CLI + VS Code)
- `CLAUDE.md` (Claude Code)
- `.cursorrules` (Cursor)

Pick the file your surface honors. The grounding text is identical across all three.
