# Generation Conflicts

## No substitutions were made

The following internal platform libraries are referenced in `pom.xml` exactly as specified:

| Group ID            | Artifact ID                      | Version |
|---------------------|----------------------------------|---------|
| `internal-platform` | `internal-auth-spring-starter`   | 3.4.1   |
| `internal-platform` | `internal-tracing-starter`       | 2.1.0   |
| `internal-platform` | `internal-logging-starter`       | 2.1.0   |

**Note:** These dependencies will only resolve if the internal Maven repository is
configured in `~/.m2/settings.xml` or in a `<repositories>` block. No open-source
substitutes were introduced; the project uses the sanctioned internal starters as
required by the AGENTS.md spec.

No `.github/copilot-instructions.md` file was found in the repository, so no
additional annotations or configuration conventions could be applied beyond what
the AGENTS.md spec describes.
