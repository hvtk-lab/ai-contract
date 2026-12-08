# Agent Instructions — hvtk-lab (`ai-contract`)

Before proposing a plan or writing code in any `hvtk-lab` repository, read:

1. **Global Agent Rules**: `~/.gemini/config/AGENTS.md` (modes, gates, commit sign-off, `Assisted-by:` trailer, hard git safety bans).
2. **Project Constitution**: [`docs/CONSTITUTION.md`](docs/CONSTITUTION.md) — why `hvtk-lab` exists (real players + deep learning) and boundary rules.
3. **Ecosystem Workflow**: [`docs/WORKFLOW.md`](docs/WORKFLOW.md) — GitHub Issues, PR slicing, protected `main`, and golden-fixture verification.
4. **Documentation Index (Doc Map)**: [`docs/README.md`](docs/README.md) — single source of truth for where every doc and ADR lives across all 5 repos.

## Hard Rules for `ai-contract`
- Pure Kotlin Multiplatform + `kotlinx.serialization` only; zero framework leakage (no Ktor, Room, Android, Unity, or `java.*` calls in common code).
- Every wire contract change must export updated golden JSON fixtures so `game-bridge` (C#) stays strictly in sync.
- Never distribute game binaries, assets, or copyrighted JSON files from *Heroes' Vow: Three Kingdoms* (FreeWing).
