# Quickstart

[Home](../../README.md) · [Deutsch](../de/quickstart.md)

Install JDK 17 and Gradle 8.9 from official distributions. Run from repository root.

```sh
gradle jvmChecks webChecks
gradle :kotlin-core:run
gradle :backend:run
# in another terminal
curl http://localhost:8080/health
curl http://localhost:8080/square/7
```

Android: install SDK platform 35, configure ANDROID_HOME or local.properties and run `gradle -Pandroid=true :android:assembleDebug`. Install the debug APK on a test device only. iOS: on macOS with Xcode run `gradle -Pios=true :multiplatform:compileKotlinIosSimulatorArm64`. Desktop: `gradle :desktop:run` in a graphical session. Web: `gradle :web:jsBrowserDevelopmentRun`. Container: `docker compose up --build`.

No tokens required for examples. Stop the local server with Ctrl+C. Do not expose demo services to the public internet.
