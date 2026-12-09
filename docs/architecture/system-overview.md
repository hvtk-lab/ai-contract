# Hero AI — System Overview

## 1. High-Level Topology

The Hero AI Suite separates in-game Unity IL2CPP hooks from business logic, persistence, and UI:

```mermaid
flowchart LR
    Game["game-bridge (C# BepInEx)\nRead state, forward events, apply commands"]
    Server["hero-ai-server (Kotlin Ktor + Room 3)\nSocialEngine, MindEngine, memory.db"]
    UI["hero-ai-dashboard (Compose Multiplatform)\nOn-demand desktop / web UI"]
    LLM["Optional Local/Remote LLM\nOllama / DeepSeek / Qwen"]

    Game -- "HTTP POST (async, non-blocking)\n/session/sync, /events/batch" --> Server
    Game <-- "HTTP GET /inbox" --> Server
    UI <-- "HTTP REST + WebSocket /ws/live" --> Server
    Server -. "Optional async completion\n(Offline fallback)" .-> LLM
```

## 2. Responsibilities & Boundaries

| Component | Owns | Does NOT Own |
|---|---|---|
| `game-bridge` | IL2CPP/Harmony hooks, non-blocking HTTP client, applying in-game commands (`favor`, `sworn sibling`, `couple`, toast/popup), sync-critical local hooks | Social formulas, AI memory DB, suggestion logic, rich UI |
| `hero-ai-contract` | Wire DTOs (`@Serializable`), exported golden JSON fixtures, cross-repo engineering docs | Runtime HTTP/DB/UI dependencies |
| `hero-ai-server` | `SocialEngine`, `MindEngine`, Room 3 (`memory.db`), campaign/rewind isolation, optional Rust `UniFFI` compute & LLM calls | Unity/IL2CPP proxies or game assets |
| `hero-ai-dashboard` | On-demand visual inspection of hero memories, hierarchy chain, and server config | Direct access to `Save*.dat` or game memory |

## 3. Planned Evolution
- **Phase 1**: Contract + `hero-ai-server` MVP + thin `game-bridge` running `SocialEngine` (`v1.4.2` parity).
- **Phase 2**: `MindEngine` (3-axis capability/official suggestion model) + `hero-ai-dashboard`.
- **Phase 3**: Optional Rust compute library via Mozilla `UniFFI` inside `hero-ai-server` (e.g. hybrid memory ranking / supply graph).
