# hvtk-lab — Constitution

*Honest "why" and boundary rules shared across all 5 `hvtk-lab` repositories. Changes only via deliberate PR.*

## 1. Core Purpose

> **Build genuinely fun, reliable, free community mods for *Heroes' Vow: Three Kingdoms* with real players — while mastering C# Unity IL2CPP modding, Kotlin Multiplatform / Compose Multiplatform, Rust ↔ Kotlin FFI (`UniFFI`), and Local AI.**

Success means two things together:
1. **Players actually enjoy and trust the mod** (stable, low RAM/CPU overhead, zero save corruption, clear install & fallback).
2. **I deeply own the engineering** — understanding game hooks, event-driven sidecar sync, memory DBs, and cross-language FFI rather than treating generated code as a black box.

## 2. Boundary Rules

- **Free & Clean**: All mods are 100% free (no paywalls, no gated features). Never redistribute FreeWing game DLLs, 3D models, art, or raw game JSON files. Voluntary donations only.
- **Thin Game Bridge, Rich Local Server**: Keep the C# BepInEx plugin minimal (read state, forward events, apply commands, run sync-critical hooks). Keep social/AI business logic, memory persistence, and UI outside the Unity process.
- **One Source of Truth on the Wire**: `ai-contract` owns the DTOs and golden JSON fixtures. `ai-server` and `ai-dashboard` consume Kotlin modules directly; `game-bridge` (C#) validates against exported golden fixtures.
- **Respect Player Hardware**: Never block the Unity main thread with network I/O, never corrupt save files, and keep the local server lightweight (target `-Xmx128m` on 16 GB machines).
- **Verify Before Shipping**: Every engine rule (save/load rewind, campaign isolation, hierarchy capability routing) must have deterministic automated tests before testing in-game.
