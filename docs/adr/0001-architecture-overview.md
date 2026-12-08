# ADR-0001: Decoupled 3-Tier Architecture & Independent Memory DB

- **Date**: 2026-12-09
- **Status**: Accepted

## Context
*Heroes' Vow: Three Kingdoms* runs Unity IL2CPP + BepInEx 6 and consumes 9–16 GB Commit on a 16 GB RAM PC. Keeping complex AI social/mind logic, persistence, and rich UI inside the C# BepInEx DLL causes slow iteration (requires full game exit to reload), `TKUIKit` UI limits, and `Save*.dat` persistence issues. We also want to separate pure-JSON tweaks and keep sync-critical hooks safe.

## Decision
1. **3-Tier Split across `hvtk-lab`**:
   - `game-bridge` (C#): thin forwarder + command executor for async mods (`AISocial`); sync-critical hooks (`DistrictLock`, `BirthGenderRatio`, `ModVietHoaBridge`) stay local (using policy cache only if needed).
   - `ai-server` (Kotlin `Ktor` + `Room 3` `@Fts5` + `BundledSQLiteDriver` WAL, tuned `-Xmx128m`, bind `127.0.0.1`): owns `SocialEngine`, `MindEngine`, independent SQLite DB at `%LOCALAPPDATA%\AISocialSidecar\data\memory.db`, and optional OpenAI-compatible LLM client.
   - `ai-dashboard` (Compose Multiplatform Desktop/Web): connects via HTTP REST + WebSocket on demand.
   - `tweaks`: standalone pure-JSON mod, outside the sidecar.
2. **Multi-Campaign Isolation & Save/Load Rewind**:
   - Isolate data by `player_id` + `campaign_key = hash(player_id | player_name | birth_year)`.
   - Soft-revert (`is_reverted = 1`) rows with `game_day > current_day` when a save rollback is detected.
3. **3-Axis AI Suggestion Model**:
   - Capabilities unlocked by **Territorial Scope** (`FAMILY / SECTOR_OFFICER / GOVERNOR / VICEROY / RULER`) × **Global Official Position** × **Hero Personality & Memory**, with conditional direct escalation (high rank, close bond, or crisis).
4. **Future Rust ↔ Kotlin Interop**:
   - After Kotlin MVP ships, add an optional Rust compute library via **Mozilla UniFFI** (e.g. hybrid memory/vector scoring or supply graph) loaded in-process by `ai-server`, keeping domain logic in Kotlin.

## Trade-offs
- **Positive**: Hot-reload AI logic without restarting the game; zero save-file corruption; 100% shared Kotlin models between server and dashboard; clean open-source boundaries.
- **Negative**: Requires running the local server for `SocialEngine`/`MindEngine` (game runs cleanly as vanilla if server is off); C# bridge must verify mirror DTOs against `ai-contract` golden JSON fixtures.
