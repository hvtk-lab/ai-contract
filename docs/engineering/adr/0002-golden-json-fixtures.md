# ADR-0002: Golden JSON Fixtures for Kotlin–C# Wire Sync

- Status: **Accepted**

## Context

`hero-ai-server` and `hero-ai-dashboard` consume `hero-ai-contract` (Kotlin Multiplatform) directly, while `game-bridge` runs inside BepInEx 6 on `.NET` (C#). We need to prevent wire schema drift between Kotlin and C# without pulling in a heavy multi-language codegen toolchain for a small set of bridge messages.

## Decision

Keep `hero-ai-contract` as the single source of truth and export **golden JSON fixture files** for every bridge wire payload (`session/sync`, `events/batch`, `inbox`, `commands`). `game-bridge` maintains a minimal set of thin C# mirror DTOs verified against those exported golden fixtures in automated `dotnet test` checks.

## Outcomes

### Positive Outcomes
- Zero extra codegen tooling in the build pipeline.
- Any field rename or enum/discriminator change in `hero-ai-contract` breaks `game-bridge` CI tests immediately.

### Negative Outcomes
- C# mirror DTO edits still require manual updates when `hero-ai-contract` adds new fields.
