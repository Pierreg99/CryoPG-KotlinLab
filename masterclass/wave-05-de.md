# Wave 05 — Geräte, UI und Release
[Roadmap](README.md) · [English](wave-05-en.md) · [Nachweise](../docs/wave-05-evidence.md)

- Android: SDK 35 und autorisierten Emulator/Gerät bereitstellen, dann `./gradlew -Pandroid=true :android:connectedDebugAndroidTest`. Rotation und Activity-Neuerstellung prüfen. Ein kompiliertes Test-APK ist kein Gerätetest.
- Studio: `xvfb-run -a ./gradlew -Pstudio=true -PstudioUi=true :studio:test --tests '*StudioUiTest'` unter Linux; echte Anzeige unter anderen Desktop-Systemen.
- KMP: `./gradlew -PkmpLocks=true :multiplatform:resolveKmpJvmLocks --write-locks`, danach denselben Task ohne --write-locks mit --offline. Nur echte Kandidaten prüfen und übernehmen.
- Release: APK-SHA256 mit heruntergeladenem APK vergleichen, CI-SHA, Artefakt-ID und Testbericht dokumentieren; kein Signing oder Upload ohne Freigabe.
- Phasen 19, 20 und 60 am früheren Commit bestätigt. Phase 30 implementiert, Gerätetest offen. Phase 40 erst bei kompletter Zielmatrix abnehmen.
