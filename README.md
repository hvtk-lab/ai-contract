# hero-ai-contract

Kotlin Multiplatform shared contracts (DTOs + JSON schema) between game bridge, AI server and dashboard.

> Fan-made project. Not affiliated with, endorsed by, or sponsored by FreeWing. No game assets are distributed here.

## Contract packages

Pull requests and pushes to main build and verify a temporary package. Pushing
a tag such as `contract-v1.2.3` on a commit in main's history also attests
and publishes `hero-ai-contract-1.2.3.zip` as a GitHub Release asset.

The archive contains a file-based Maven repository in `maven/` and golden
JSON samples in `fixtures/v1/`. For a release consumer, verify the ZIP
against the expected tag and reviewed commit before extraction:

```powershell
gh attestation verify hero-ai-contract-1.2.3.zip --repo hvtk-lab/hero-ai-contract `
  --signer-workflow hvtk-lab/hero-ai-contract/.github/workflows/contract.yml `
  --source-ref refs/tags/contract-v1.2.3 --source-digest $expectedCommit
```

Point Gradle at the extracted `maven/` directory and use the same version for
`io.github.hvtklab.heroai.contract` modules `common`, `bridge` and `dashboard`.
See [the standalone consumer](verification/settings.gradle.kts) for repository
configuration. Local development can keep using `includeBuild("../hero-ai-contract")`.
