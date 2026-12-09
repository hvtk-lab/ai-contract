# ADR-0001: Hero AI 3-Tier Architecture & Independent Memory DB

- **Date**: 2026-12-09
- **Status**: Accepted

## Context
*Heroes' Vow: Three Kingdoms* runs Unity IL2CPP + BepInEx 6 and consumes 9–16 GB Commit on a 16 GB RAM PC. Keeping complex Hero AI social/mind logic, persistence, and rich UI inside the C# BepInEx DLL causes slow iteration (requires full game exit to reload), `TKUIKit` UI limits, and `Save*.dat` persistence issues.

## Decision
1. **3-Tier Split for the Hero AI Suite**:
   - `game-bridge` (C#): thin forwarder + command executor for async Hero AI events; sync-critical hooks (`DistrictLock`, `BirthGenderRatio`, `ModVietHoaBridge`) stay local in C#.
   - `hero-ai-server` (Kotlin `Ktor` + `Room 3` `@Fts5` + `BundledSQLiteDriver` WAL, tuned `-Xmx128m`, bind `127.0.0.1`): owns `SocialEngine`, `MindEngine`, independent SQLite DB at `%LOCALAPPDATA%\AISocialSidecar\data\memory.db`, and optional OpenAI-compatible LLM client.
   - `hero-ai-dashboard` (Compose Multiplatform Desktop/Web): connects via HTTP REST + WebSocket on demand.
   - `hero-ai-contract` (Kotlin Multiplatform): SSOT for Hero AI wire DTOs and exported golden JSON fixtures verified by `game-bridge` C# unit tests.
2. **Multi-Campaign Isolation & Save/Load Rewind**:
   - Isolate data by `player_id` + `campaign_key = hash(player_id | player_name | birth_year)`.
   - Soft-revert (`is_reverted = 1`) rows with `game_day > current_day` when a save rollback is detected.
3. **3-Axis Hero Suggestion Model**:
   - Capabilities unlocked by **Territorial Scope** (`FAMILY / SECTOR_OFFICER / GOVERNOR / VICEROY / RULER`) × **Global Official Position** × **Hero Personality & Memory**, with conditional direct escalation (high rank, close bond, or crisis).
4. **Future Rust ↔ Kotlin Interop**:
   - After Kotlin MVP ships, add an optional Rust compute library via **Mozilla UniFFI** (e.g. hybrid memory/vector scoring or supply graph) loaded in-process by `hero-ai-server`, keeping domain logic in Kotlin.

## Trade-offs
- **Positive**: Hot-reload Hero AI logic without restarting the game; zero save-file corruption; 100% shared Kotlin models between server and dashboard; clean open-source boundaries.
- **Negative**: Requires running `hero-ai-server` for Hero AI features (game runs cleanly as vanilla if server is off); `game-bridge` must verify thin mirror DTOs against `hero-ai-contract` golden JSON fixtures.
