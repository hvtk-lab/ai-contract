# hvtk-lab — Documentation Index (Doc Map)

Single Source of Truth (SSOT) index for the `hvtk-lab` ecosystem: `ai-contract`, `ai-server`, `game-bridge`, `ai-dashboard`, and `tweaks`.

*One question → one home. Extend an existing document before creating a new one.*

## 0. Doc Map

| # | Question | Lives in |
|---|---|---|
| 1 | How do I collaborate with AI & Git safety rules? | `~/.gemini/config/AGENTS.md` (global) |
| 2 | Why does `hvtk-lab` exist & what are the non-negotiables? | [`CONSTITUTION.md`](./CONSTITUTION.md) |
| 3 | How does a change go from idea to merged `main`? | [`WORKFLOW.md`](./WORKFLOW.md) |
| 4 | What must an agent know before editing a repo? | `<repo>/AGENTS.md` |
| 5 | What is on the wire (DTOs & golden JSON fixtures)? | `ai-contract` Kotlin modules + exported fixtures |
| 6 | Why was a major architectural decision made? | [`docs/adr/`](./adr/) |
| 7 | What are we building now / next? | GitHub Issues in each repo (cross-repo in `ai-contract`) |

## 1. Repositories in `hvtk-lab`

| Repository | Stack | Role |
|---|---|---|
| [`ai-contract`](https://github.com/hvtk-lab/ai-contract) | Kotlin Multiplatform (`kotlinx.serialization`) | Wire DTOs, golden JSON fixtures, ecosystem docs & ADRs |
| [`ai-server`](https://github.com/hvtk-lab/ai-server) | Kotlin (`Ktor` + `Room 3` `@Fts5` + optional Rust `UniFFI`) | Local sidecar: `SocialEngine`, `MindEngine`, independent `memory.db`, optional LLM |
| [`game-bridge`](https://github.com/hvtk-lab/game-bridge) | C# (`.NET` / BepInEx 6 IL2CPP / Harmony) | Thin in-game bridge: read state, forward events, apply commands |
| [`ai-dashboard`](https://github.com/hvtk-lab/ai-dashboard) | Kotlin (`Compose Multiplatform` Desktop/Web) | On-demand UI for hero memories, hierarchy chain, suggestions, LLM config |
| [`tweaks`](https://github.com/hvtk-lab/tweaks) | Pure JSON | Standalone balance tweaks (`GameValue`, `Ci_Building`, `HeroTitle`) |

## 2. Architecture Decision Records (ADRs)

| ADR | Date | Status | Summary |
|---|---|---|---|
| [ADR-0001](./adr/0001-architecture-overview.md) | 2026-12-09 | `Accepted` | Decoupled 3-tier architecture, Kotlin Ktor + Room 3 sidecar, 3-tier save/load rewind, 3-axis role/official suggestion engine, and hook inventory |
