# ADR-0001: Decoupled Local Kotlin Sidecar (`Ktor` + `Room 3`)

- Status: **Accepted**

## Context

*Heroes' Vow: Three Kingdoms* runs on Unity IL2CPP + BepInEx 6 and has a heavy memory footprint on typical 16 GB RAM player machines. Embedding `SocialEngine`, AI memory storage, and rich UI inside the C# BepInEx DLL causes slow iteration (requires full game exit to reload), `TKUIKit` UI constraints, and unreliable `Save*.dat` persistence. We also want to own the mod's core business logic in clean, strongly-typed Kotlin—a stack (Android/KMP) the maintainers already know well—while sharing models with `hero-ai-dashboard` and keeping RAM overhead minimal.

## Decision

Move `SocialEngine`, `MindEngine`, and persistence out of the Unity process into a local `127.0.0.1` HTTP/WebSocket sidecar (`hero-ai-server`) built with **Kotlin + Ktor + Room 3 (`androidx.room3`, `@Fts5`, `BundledSQLiteDriver` WAL)**, tuned with `-Xmx128m`. `game-bridge` remains a thin non-blocking C# forwarder and command executor.

## Outcomes

### Positive Outcomes
- Hot-reload AI logic and DB schemas without restarting `ThreeKingdom.exe`.
- 100% shared Kotlin DTOs and domain models between `hero-ai-contract`, `hero-ai-server`, and `hero-ai-dashboard`.
- Zero risk of corrupting game `Save*.dat` files; game runs cleanly as vanilla if the server is offline.

### Negative Outcomes
- Adds ~70–120 MB JVM RAM overhead while the server runs alongside the game.
- Players must launch `hero-ai-server` for Hero AI features to activate.
