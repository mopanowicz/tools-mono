# tools-mono

A monorepo containing standalone utilities and small web applications with a shared Git history.

## Projects

| Directory | Description | Documentation |
| :--- | :--- | :--- |
| `block-ips/` | Shell scripts (`firewall-cmd`) for blocking and diffing IP address lists. | [block-ips/NOTES.md](block-ips/NOTES.md) |
| `extract-ips/` | Java/Maven utility for extracting IP addresses from logs with blacklist/whitelist support. | [extract-ips/NOTES.md](extract-ips/NOTES.md) |
| `insomnia/` | Java/Quarkus CLI utility that prevents the system from going to sleep. | [insomnia/README.md](insomnia/README.md) |
| `loop-timer/` | Interval timer web app (Angular + TypeScript + Vitest) with audio cues and haptic feedback. | [loop-timer/README.md](loop-timer/README.md) |
| `wait-for-db/` | Java/Maven (JDBC) utility that waits for a database to become available. | [wait-for-db/README.md](wait-for-db/README.md) |
| `zakupy-z-ai/` | Local web app (Python 3 + SQLite) for managing household shopping lists, stores, and shelves. | [zakupy-z-ai/README.md](zakupy-z-ai/README.md) |

## Commit Convention

All commits in this repository use a prefix identifying the project (exact subdirectory name) followed by a **lowercase** description:

```text
<directory>: <short imperative description>
```

### Guidelines
- **Project prefix**: use the exact subdirectory name (`block-ips`, `extract-ips`, `insomnia`, `loop-timer`, `wait-for-db`, `zakupy-z-ai`).
- **Repository-wide changes**: use the `repo:` prefix for root-level files or changes spanning the entire repository.
- **One commit = one project**: avoid mixing unrelated changes from different projects in a single commit.
- **Message style**: English, imperative mood, lowercase first letter after the colon, subject line up to ~72 characters. Add extra context (*why*) in the commit body after a blank line.

### Examples
```text
zakupy-z-ai: add CSV export
loop-timer: prevent duplicate tick on reset
repo: add root README
```

### Useful Git Commands
```bash
# History of a specific project
git log --oneline -- zakupy-z-ai/
git log --oneline -- loop-timer/

# Filter commits by subject prefix
git log --oneline --grep="^loop-timer:"
```
