# Hero AI Suite — Documentation Index (Doc Map)

Documentation index for the **Hero AI Suite** (`hero-ai-contract`, `hero-ai-server`, `hero-ai-dashboard`, and the Hero AI wire of `game-bridge`).

*Org-wide Constitution, Workflow, and PR template live in [`hvtk-lab/.github`](https://github.com/hvtk-lab/.github).*

## 0. Doc Map (Hero AI Suite)

| # | Question | Lives in |
|---|---|---|
| 1 | How do I work with AI & Git safety rules? | `~/.gemini/config/AGENTS.md` (global) |
| 2 | Why does `hvtk-lab` exist & how do PRs/Issues work? | [`hvtk-lab/.github`](https://github.com/hvtk-lab/.github) (`CONSTITUTION.md`, `WORKFLOW.md`) |
| 3 | What must an agent know before editing this repo? | `<repo>/AGENTS.md` (unique per repo) |
| 4 | What is on the wire (Hero AI DTOs & golden fixtures)? | `hero-ai-contract` Kotlin modules + exported JSON fixtures |
| 5 | Why was a Hero AI architectural decision made? | [`docs/adr/`](./adr/) |
| 6 | What are we building now / next for Hero AI? | GitHub Issues in `hero-ai-contract` (cross-repo) or each repo |

## 1. Repositories in the Hero AI Suite

| Repository | Stack | Role |
|---|---|---|
| [`hero-ai-contract`](https://github.com/hvtk-lab/hero-ai-contract) | Kotlin Multiplatform (`kotlinx.serialization`) | Wire DTOs, golden JSON fixtures, Hero AI ADRs |
| [`hero-ai-server`](https://github.com/hvtk-lab/hero-ai-server) | Kotlin (`Ktor` + `Room 3` `@Fts5` + optional Rust `UniFFI`) | Local sidecar: `SocialEngine`, `MindEngine`, independent `memory.db`, optional LLM |
| [`hero-ai-dashboard`](https://github.com/hvtk-lab/hero-ai-dashboard) | Kotlin (`Compose Multiplatform` Desktop/Web) | On-demand UI for hero memories, hierarchy chain, suggestions, LLM config |
| [`game-bridge`](https://github.com/hvtk-lab/game-bridge) | C# (`.NET` / BepInEx 6 IL2CPP / Harmony) | Thin in-game bridge forwarding Hero AI events and applying commands |

## 2. Architecture Decision Records (ADRs)

| ADR | Date | Status | Summary |
|---|---|---|---|
| [ADR-0001](./adr/0001-architecture-overview.md) | 2026-12-09 | `Accepted` | Decoupled 3-tier Hero AI architecture, Kotlin Ktor + Room 3 sidecar, 3-tier save/load rewind, 3-axis role/official suggestion engine, and hook inventory |
