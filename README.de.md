![CryoPG KotlinLab Engineering Masterclass](assets/banner.svg)

# Kotlin-OM · ASTRA

[![Schnellstart](assets/cta/start.svg)](docs/de/quickstart.md) [![100 Phases](assets/cta/roadmap.svg)](masterclass/README.md) [![Agent Team](assets/cta/agents.svg)](.agents/README.md) [![English](assets/cta/en.svg)](README.md)

Ein Kotlin-Engineering-Labor mit zwölf Lernbereichen, ausführbaren Referenzbeispielen und einem 100-Phasen-Lernplan. Der Nachweisstand steht im Cockpit; die vollständige Phasenabnahme ist von der CI getrennt.


## ASTRA · Projektcockpit

[![Open ROADMAP: 100 phases / Phasen](assets/cockpit/roadmap.svg)](masterclass/README.md) [![Open PROGRESS: Evidence / Nachweise](assets/cockpit/progress.svg)](docs/operations/PROGRESS.md) [![Open PLAN: Next gates / Etappen](assets/cockpit/plan.svg)](docs/operations/PLAN.md)

[![Open HANDOFF: Engineering transfer](assets/cockpit/handoff.svg)](docs/operations/HANDOFF.md) [![Open HANDOVER: Runbook / Betrieb](assets/cockpit/handover.svg)](docs/operations/HANDOVER.md)

[ROADMAP](masterclass/README.md) · [PROGRESS](docs/operations/PROGRESS.md) · [PLAN](docs/operations/PLAN.md) · [HANDOFF](docs/operations/HANDOFF.md) · [HANDOVER](docs/operations/HANDOVER.md)

**Nachweisstand:** 7/7 CI-Jobs am Hauptbranch-Commit `87a33d8` ([CI run 49732322593](https://github.com/Pierreg99/Kotlin-OM/actions/runs/49732322593)). 6 historisch abgenommene Phasen · 88 implementiert, Abnahme offen · 6 offen. Keine vollständige Release-Freigabe.

## Entwicklungsbereiche

| Bereich | Referenzbeispiel |
|---|---|
| <img src="assets/icons/kotlin-core.svg" alt="" width="32"> [Kotlin-Grundlagen und Coroutines](engineering/kotlin-core/README.md) | JVM-CLI, sealed Results, strukturierte Nebenläufigkeit |
| <img src="assets/icons/android.svg" alt="" width="32"> [Android](engineering/android/README.md) | Jetpack-Compose-Zähler und Zustandswiederherstellung |
| <img src="assets/icons/multiplatform.svg" alt="" width="32"> [Multiplattform](engineering/multiplatform/README.md) | Gemeinsames JVM/JS/iOS-Domänenmodell |
| <img src="assets/icons/backend.svg" alt="" width="32"> [Backend](engineering/backend/README.md) | Ktor-HTTP-API und Routentests |
| <img src="assets/icons/desktop.svg" alt="" width="32"> [Desktop](engineering/desktop/README.md) | JVM-Swing-Anwendung und testbare Logik |
| <img src="assets/icons/web.svg" alt="" width="32"> [Web](engineering/web/README.md) | Kotlin/JS-Browseranwendung mit gemeinsamem Modell |
| <img src="assets/icons/data.svg" alt="" width="32"> [Datenengineering](engineering/data/README.md) | JDBC-SQLite-Transaktion und parametrisierte Abfragen |
| <img src="assets/icons/ai-bots.svg" alt="" width="32"> [KI und Bots](engineering/ai-bots/README.md) | Offline-Bot-Adapter mit begrenzten Eingaben |
| <img src="assets/icons/games.svg" alt="" width="32"> [Spieleentwicklung](engineering/games/README.md) | Deterministische Fixed-Step-Simulation |
| <img src="assets/icons/security.svg" alt="" width="32"> [Sicherheit](engineering/security/README.md) | HMAC-Signaturvalidierung und Negativtests |
| <img src="assets/icons/testing.svg" alt="" width="32"> [Tests und Performance](engineering/testing/README.md) | Vertragstests und JVM-Benchmark-Beispiel |
| <img src="assets/icons/devops.svg" alt="" width="32"> [DevOps und Cloud](engineering/devops/README.md) | Validierte Konfiguration, Container und CI |

## Schnellstart

JDK 17 · Gradle 8.9 · Kotlin 2.1.21

```sh
gradle jvmChecks webChecks
gradle :kotlin-core:run
gradle :backend:run
```

[Architektur](docs/de/architecture.md) · [Mitwirken](CONTRIBUTING.md) · [Security](SECURITY.md) · [Agentenvertrag](AGENTS.md)

Android benötigt SDK 35; iOS benötigt macOS/Xcode. Android- und iOS-Checks sind opt-in. Desktop verwendet Swing; Web verwendet Kotlin/JS. Die KI-Demo ist offline. Kein produktionsreifer Release, kein Geräte- oder Sicherheits-Audit behauptet. Keine Lizenz wurde ohne Entscheidung des Eigentümers hinzugefügt.

## Wave 03

[Compose Desktop Studio](engineering/studio/README.md) · [Masterclass-Übung](masterclass/wave-03-de.md)

Offizieller Gradle-Wrapper enthalten. Siehe [Wave-06-Nachweise](docs/wave-06-evidence.md) und [Fortschritt](docs/operations/PROGRESS.md).
