# Wave 04 evidence / Nachweise

Baseline: 60419bd14ca466259a6c63c945e6faba446ae61d. [Run 49448119110](https://github.com/Pierreg99/Kotlin-OM/actions/runs/49448119110).

| Job | Job ID | Observed result |
|---|---:|---|
| docs | 152214469184 | success |
| JS | 152214469390 | success |
| iOS | 152214469464 | success; iosSimulatorArm64Test executed; BUILD SUCCESSFUL, 4 tasks executed |
| Windows JVM | 152214469540 | success |
| container | 152214469544 | failure: Kotlin JVM plugin marker 2.1.21 unresolved inside Docker |
| Android | 152214469570 | success; unit tests and assembleDebug |
| Linux JVM | 152214470026 | success; wrapper JAR checksum OK, wrapper version, lock generation and offline replay, Studio test and jar |

## Artifacts

- Android ZIP artifact 16836364057, 8,858,249 bytes, GitHub-reported SHA256 3166757ba4b4165d33a77ac5fce4b0aae8a4f14e5a16a9c4d6fe79d16ece7463. This digest identifies the ZIP, not the APK.
- JVM lock ZIP artifact 16836343939, 5,081 bytes, independently downloaded and SHA256 verified: 979317bc4a8cbe5e7c30a6546387def980ea63c78f412c5a315888ecd5ac6bc9. All nine extracted lockfiles have identical Git blob hashes after import (six identical generic locks, one each for backend, data and core).
- Generic lock blob 57a1ec057d5162c1c94f7eafc0652d44b20259c8; backend 573dc2deeba5f1d4d3b496643c614f4397ac4615; data 6f0325f547c958be13c2fdb6f57dc8153a94bb7f; core f33d2efe8477c1f182e28e8fadc5ce3d5fdf7da0.

## Changes / Änderungen

Restore documented Gradle 8.9 and JRE 17 in Docker (baseline had drifted to Gradle 9.9/JRE 25). Use official wrapper and committed backend locks. This targets the environment discrepancy; exact cause of the plugin repository resolution failure remains uncertain. Container tests now also check square endpoint and install cleanup trap before build. Restrict strict lock activation to four resolved JVM configurations; verify checked-in locks rather than regenerating them. Add generic transform and bounded cancellation tests (phases 19, 20).

Baseline verified phases 29, 97, 99; new-commit regression pending. All native GUI smoke tests, Android rotation, signed release, complete KMP lock coverage and iOS app packaging remain NOT_RUN. No merge, provider spend or release. / Sechs von sieben Basisjobs bestanden; die Docker-Reparatur und neuen Tests benötigen erneute CI. Keine Geräte- oder UI-Abnahme behauptet.
