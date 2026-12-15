# Wave 03 — Multiplattform-Engineering
[Roadmap](README.md) · [English](wave-03-en.md)

1. Bestehende JVM-/JS-Regression: `./gradlew jvmChecks webChecks`.
2. Studio: `./gradlew -Pstudio=true :studio:test :studio:run`. Eine weitere Aktion im StudioState ergänzen und vor der UI-Änderung testen.
3. Android mit SDK 35: `./gradlew -Pandroid=true :android:testDebugUnitTest :android:assembleDebug`. Nur auf autorisiertem Emulator installieren; Rotation und Reset prüfen.
4. Unter ARM64-macOS/Xcode: `./gradlew -Pios=true :multiplatform:iosSimulatorArm64Test`. Native Testausführung, keine iOS-App.
5. JVM-Locks erzeugen: `./gradlew -PlockDependencies=true resolveJvmLocks --write-locks`; offline reproduzieren mit `./gradlew -PlockDependencies=true resolveJvmLocks --offline`. Erzeugte Dateien vor Commit prüfen; CI-Artefakt ist kein eingecheckter Lockfile.
6. Wrapper-JAR anhand offizieller [Gradle-Prüfsummen](https://gradle.org/release-checksums/) prüfen. Unter Windows gradlew.bat verwenden.

Abnahme: echte Befehlsausgabe zum exakten SHA, APK-Hash, Simulator-Testbericht, geprüfter Lockfile-Diff und manueller UI-Nachweis. Keine Freigabe ohne Belege.
