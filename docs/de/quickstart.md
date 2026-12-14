# Schnellstart

[Start](../../README.de.md) · [English](../en/quickstart.md)

JDK 17 und Gradle 8.9 aus offiziellen Quellen installieren. Befehle im Repository-Stamm ausführen.

```sh
gradle jvmChecks webChecks
gradle :kotlin-core:run
gradle :backend:run
# in einem weiteren Terminal
curl http://localhost:8080/health
curl http://localhost:8080/square/7
```

Android: SDK-Plattform 35 installieren, ANDROID_HOME oder local.properties konfigurieren, `gradle -Pandroid=true :android:assembleDebug` ausführen. Debug-APK nur auf Testgeräten installieren. iOS: unter macOS mit Xcode `gradle -Pios=true :multiplatform:compileKotlinIosSimulatorArm64`. Desktop: `gradle :desktop:run` in grafischer Sitzung. Web: `gradle :web:jsBrowserDevelopmentRun`. Container: `docker compose up --build`.

Keine Tokens für Beispiele nötig. Lokalen Server mit Strg+C beenden. Lerndienste nicht öffentlich exponieren.
