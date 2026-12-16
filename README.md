![CryoPG KotlinLab Engineering Masterclass](assets/banner.svg)

# CryoPG KotlinLab · ASTRA

[![Quickstart](assets/cta/start.svg)](docs/en/quickstart.md) [![100 Phases](assets/cta/roadmap.svg)](masterclass/README.md) [![Agent Team](assets/cta/agents.svg)](.agents/README.md) [![Deutsch](assets/cta/de.svg)](README.de.md)

A Kotlin engineering lab with twelve learning domains, runnable reference examples and a 100-phase curriculum. Status: initial implementation; build and runtime evidence pending successful CI.

## Engineering cockpit

| Domain | Reference example |
|---|---|
| <img src="assets/icons/kotlin-core.svg" alt="" width="32"> [Core & Coroutines](engineering/kotlin-core/README.md) | JVM CLI, sealed results, structured concurrency |
| <img src="assets/icons/android.svg" alt="" width="32"> [Android](engineering/android/README.md) | Jetpack Compose counter and state restoration |
| <img src="assets/icons/multiplatform.svg" alt="" width="32"> [Multiplatform](engineering/multiplatform/README.md) | Shared JVM/JS/iOS domain model |
| <img src="assets/icons/backend.svg" alt="" width="32"> [Backend](engineering/backend/README.md) | Ktor HTTP API and in-process route tests |
| <img src="assets/icons/desktop.svg" alt="" width="32"> [Desktop](engineering/desktop/README.md) | JVM Swing application and headless logic |
| <img src="assets/icons/web.svg" alt="" width="32"> [Web](engineering/web/README.md) | Kotlin/JS browser application using shared model |
| <img src="assets/icons/data.svg" alt="" width="32"> [Data Engineering](engineering/data/README.md) | JDBC SQLite transaction and parameterized queries |
| <img src="assets/icons/ai-bots.svg" alt="" width="32"> [AI & Bots](engineering/ai-bots/README.md) | Offline bot adapter with bounded inputs |
| <img src="assets/icons/games.svg" alt="" width="32"> [Game Engineering](engineering/games/README.md) | Deterministic fixed-step simulation |
| <img src="assets/icons/security.svg" alt="" width="32"> [Security](engineering/security/README.md) | HMAC signature validation and negative tests |
| <img src="assets/icons/testing.svg" alt="" width="32"> [Testing & Performance](engineering/testing/README.md) | Contract tests and JVM benchmark sample |
| <img src="assets/icons/devops.svg" alt="" width="32"> [DevOps & Cloud](engineering/devops/README.md) | Validated configuration, container and CI |

## Quickstart

JDK 17 · Gradle 8.9 · Kotlin 2.1.21

```sh
gradle jvmChecks webChecks
gradle :kotlin-core:run
gradle :backend:run
```

[Architecture](docs/en/architecture.md) · [Contributing](CONTRIBUTING.md) · [Security](SECURITY.md) · [Agent contract](AGENTS.md)

Android requires SDK 35; iOS requires macOS/Xcode. Android and iOS checks are opt-in. Desktop uses Swing; web uses Kotlin/JS. AI demo is offline. No production release, device or security audit is asserted. No license added without owner decision.

## Wave 03

[Compose Desktop Studio](engineering/studio/README.md) · [Masterclass exercise](masterclass/wave-03-en.md)

Official Gradle wrapper included; new gates await CI.
