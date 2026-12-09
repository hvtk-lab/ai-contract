# Technical Design: Campaign Isolation and Save/Load Rewind

- ADR: [ADR-0001](../adr/0001-local-kotlin-sidecar.md)
- Status: **Proposed**

## Summary

Defines how `hero-ai-server` stores hero memories and social state in an independent SQLite database (`memory.db`), isolates separate player campaigns (e.g., Liu Bei vs. Cao Cao), and rewinds future records when the player loads an older save.

## Current State

Earlier in-process mod prototypes stored per-character JSON snapshots directly under the BepInEx config directory. Switching characters separated files by `PlayerId`, but two campaigns using the same hero ID collided, and loading an older save left future timestamps in memory until overwritten.

## Proposed Design

### 1. Storage Location
- Independent SQLite file (Room 3 + `BundledSQLiteDriver`, WAL mode):
  `%LOCALAPPDATA%\HVTKLab\hero-ai-server\data\memory.db`
- Kept completely outside `SaveData` and Steam game folders.

### 2. Two-Level Campaign Identity
- **Level 1 (`player_id`)**: Game character ID (`GNBJMIDPNMF`, e.g., Liu Bei vs. Cao Cao, or custom `NWJ0`).
- **Level 2 (`campaign_key`)**: Deterministic SHA-256 partition key derived from `sha256(player_id | scenario_id | player_name | birth_year)` (with optional manual `branch_id` in Dashboard if two saves still share all four):
  - `player_id`: Separates different historical characters.
  - `scenario_id`: Scenario/start-year identifier (to be verified in `game-bridge` runtime state); separates campaigns playing the same historical hero in different scenarios (e.g., Cao Cao 184 vs. Cao Cao 200).
  - `player_name`: Hero's display name; separates custom heroes (`NWJ0`) created in the same scenario.
  - `birth_year`: Hero's birth year; further distinguishes custom heroes (`NWJ0`) sharing both a scenario and a name.
- All memory, pair, and suggestion rows carry `campaign_key` as part of their partition scope.

### 3. Timeline Rewind (`Soft-Revert`)
- Every time-bound row stores `game_day = year * 360 + month * 30 + day` and `is_reverted INTEGER NOT NULL DEFAULT 0`.
- On receiving a session sync payload where `payload.game_day < campaign.last_seen_day`:
  - Inside a single Room transaction: mark `is_reverted = 1` for all rows in that `campaign_key` where `game_day > payload.game_day`, then update `campaign.last_seen_day = payload.game_day`.
- All AI queries, `@Fts5` searches, and Dashboard feeds filter `WHERE is_reverted = 0`.

## Migration and Rollout
- Phase 1 starts with a clean `memory.db` schema; any pre-existing JSON snapshots from earlier in-process prototypes remain untouched.

## Testing and Verification
- **Campaign Isolation Test**: Ingest events for `player_id = WJ10011` and `WJ10001`; assert queries for one never return rows from the other.
- **Same-Hero Collision Test**: Ingest events for two `NWJ0` campaigns with different names/birth years (and two Cao Cao campaigns with different `scenario_id` values); assert distinct `campaign_key` partitions.
- **Rewind Test**: Ingest rows at day `100` and `180`, send `session/sync` at day `120`; assert day `180` rows flip to `is_reverted = 1` and are excluded from active queries and `@Fts5` search.

## Open Technical Questions
- Should `hero-ai-server` prune `is_reverted = 1` rows older than N days to bound DB size, or retain all until manually cleared in Dashboard?
