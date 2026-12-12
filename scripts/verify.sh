#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")/.."

version="${VERSION:-0.0.0-ci}"
output="$PWD/build/verification"

./gradlew "$@" apiCheck jvmTest compileKotlinWasmJs --no-daemon -Pversion="$version"

# Isolate the test repository from developers' existing Maven packages.
./gradlew publishToMavenLocal --no-daemon -Pversion="$version" -Dmaven.repo.local="$output/maven"
./gradlew -p verification compileKotlinJvm compileKotlinWasmJs --no-daemon -PcontractVersion="$version"

archive="$output/fixtures-$version.zip"
git archive --format=zip --output="$archive" HEAD fixtures/v1
extracted="$(mktemp -d "$output/extracted.XXXXXX")"
unzip -q "$archive" -d "$extracted"
diff -r fixtures/v1 "$extracted/fixtures/v1"
