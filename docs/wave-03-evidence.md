# Wave 03 evidence / Nachweise
Baseline: 955d9dcc716dbf9fff705b90e5519483b5944efd. [CI run 49447488916](https://github.com/Pierreg99/Kotlin-OM/actions/runs/49447488916).

Observed success: container 152212317894, JVM Linux 152212318198, docs 152212318226, JS 152212318342, iOS compile 152212318351, JVM Windows 152212318555. Android 152212318256 failed: setup-android@v3 ran sdkmanager tools; package tools not found, exit 1. Removed third-party setup action in favor of validated runner SDK paths and only missing stable packages. No forced license acceptance.

New: opt-in Compose 1.8.2 JVM Studio, Android/Swing/JS consume shared Counter, native iOS simulator test task, official Gradle 8.9 wrapper from gradle/gradle v8.9.0, distribution and JAR SHA-256 per https://gradle.org/release-checksums/. New lock generation and offline replay scoped to JVM classpaths, artifact upload only; committed lockfiles pending evidence. Studio build, Android APK, simulator run and lock replay NOT_RUN at authoring. Existing six jobs must pass again. No merge or dependency-major upgrades.

DE: Sechs Basisjobs bestanden; Android scheiterte am veralteten Paket tools. Neue Prüfungen sind erst nach tatsächlichem CI-Ergebnis abgenommen.
