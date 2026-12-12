# hero-ai-contract

Kotlin Multiplatform shared contracts (DTOs + JSON schema) between game bridge, AI server and dashboard.

> Fan-made project. Not affiliated with, endorsed by, or sponsored by FreeWing. No game assets are distributed here.

## Contract packages

Local development uses `includeBuild("../hero-ai-contract")`. Run
`./scripts/verify.sh clean` in Bash with JDK 21, Git, unzip and diff to run CI
checks and compile the JVM and Wasm consumer against an isolated Maven Local.

Push a tag such as `v1.2.3` on a commit in main's history, or run **Publish
Contract Packages** on main with a new version such as `1.2.3`. Both paths
publish Kotlin modules to GitHub Packages and attach the attested
`fixtures-1.2.3.zip` containing `fixtures/v1/` to the corresponding GitHub Release.

Use `https://maven.pkg.github.com/hvtk-lab/hero-ai-contract` with package read
access for group `io.github.hvtklab.heroai.contract`. Request the same version
of `common`, `bridge` and `dashboard`. The publishing workflow uses its job token.

Verify fixtures against the reviewed commit before extraction. For a manual
release use `refs/heads/main` as the source ref instead of the tag.

```powershell
gh attestation verify fixtures-1.2.3.zip --repo hvtk-lab/hero-ai-contract `
  --signer-workflow hvtk-lab/hero-ai-contract/.github/workflows/publish.yml `
  --source-ref refs/tags/v1.2.3 --source-digest $expectedCommit
```
