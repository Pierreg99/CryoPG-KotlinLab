# Wave 03 — Multiplatform engineering exercise
[Roadmap](README.md) · [Deutsch](wave-03-de.md)

1. Run the existing JVM/JS regression: `./gradlew jvmChecks webChecks`.
2. Run `./gradlew -Pstudio=true :studio:test :studio:run`. Extend StudioState with another action and test it before editing the UI.
3. Build Android with SDK 35: `./gradlew -Pandroid=true :android:testDebugUnitTest :android:assembleDebug`. Install on an authorized emulator only; check rotation and reset.
4. On ARM64 macOS/Xcode: `./gradlew -Pios=true :multiplatform:iosSimulatorArm64Test`. This is a native test executable, not an iOS app.
5. Generate JVM locks: `./gradlew -PlockDependencies=true resolveJvmLocks --write-locks`; replay using `./gradlew -PlockDependencies=true resolveJvmLocks --offline`. Review the generated files before committing; the CI artifact is not a committed lockfile.
6. Verify wrapper JAR with the official [Gradle checksums](https://gradle.org/release-checksums/). On Windows substitute gradlew.bat.

Acceptance: actual command output at exact SHA, APK hash, simulator test report, reviewed lockfile diff, and manual UI evidence. Never claim these without receipts.
