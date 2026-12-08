# hvtk-lab — Workflow (Idea → Merged `main`)

*Operational rules shared across `ai-contract`, `ai-server`, `game-bridge`, `ai-dashboard`, and `tweaks`.*

## 1. Issue & Branch Naming (GitHub Issues)
- Track work in **GitHub Issues** in the primary repository (cross-repo issues live in `ai-contract`).
- Skip creating an issue for tiny chores (typos, dependency bumps).
- **Branch name**: `<type>/<issue>-<short-slug>` (e.g. `feat/12-session-sync`, `docs/governance`).
- **Commit message**: Conventional Commit + optional `(#<issue>)`, with required trailers:
  - `Assisted-by: <Model Name>` (when AI assisted)
  - `Signed-off-by: Nero Nguyen <neronguyenvn@gmail.com>`

## 2. Pull Requests & `main` Protection
- `main` is protected on all 5 repos via GitHub Ruleset (`Main Protection`): no deletion, no force-push, PR required, **squash-merge only**, linear history.
- **One PR = one reviewable slice** (~≤ 400 changed lines excluding generated files/fixtures).
- Every PR includes a 4-line **Ownership Note** (what changed, why, how verified, any open learning debt).
- Agents may commit on feature branches, and push only when explicitly asked. Agents never merge into `main`.

## 3. Design Records (Short ADRs)
- Record durable cross-repo architectural decisions in `ai-contract/docs/adr/NNNN-<slug>.md` (≤ 40 lines: `Context` → `Decision` → `Trade-offs`).
- Skip ADRs for localized fixes, refactors, or routine maintenance.

## 4. Cross-Language Contract Verification (Kotlin ↔ C#)
- `ai-contract` is the SSOT for wire payloads and exports **golden JSON fixtures**.
- `ai-server` and `ai-dashboard` depend on `ai-contract` directly (Kotlin Multiplatform).
- `game-bridge` (C#) maintains thin mirror DTOs verified against those golden fixtures in unit tests so schema drift fails immediately.
