# Kotlin-OM Wave 02 — CI recovery / CI-Reparatur

Baseline: 78deae89ef1ea748e609aec36125a9c332b79667. [Run 49442811643](https://github.com/Pierreg99/Kotlin-OM/actions/runs/49442811643).

| Job | Observed baseline | Change |
|---|---|---|
| JVM Linux and Windows | success | preserve |
| iOS compilation | success | preserve |
| Container | success | preserve |
| docs (152196287915) | XML parse errors in four SVG titles | escape ampersands |
| Android (152196287681) | sdkmanager command not found, exit 127 | explicit Android SDK setup and package install |
| JS (152196288189) | Kotlin Gradle plugin BOM could not be resolved from configured repositories | prioritize Maven Central for plugin artifacts; version unchanged |

The JS root cause beyond missing resolution is not established; repository ordering is a targeted mitigation, not a confirmed fix. Android setup uses a new third-party action, subject to review. The previous successful jobs must be rerun at the new SHA. No device, signed release or new CI success claimed. No merge performed.

DE: Vier erfolgreiche Jobs erhalten; drei Fehler gezielt bearbeitet. Die neue CI muss den Patch bestätigen. Keine Freigabe ohne Nachweis.
