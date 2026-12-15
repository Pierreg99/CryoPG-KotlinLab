# Wave 04 — reproduzierbares Engineering
[Roadmap](README.md) · [English](wave-04-en.md) · [Nachweise](../docs/wave-04-evidence.md)

- `./gradlew -PlockDependencies=true jvmChecks` ausführen. Erkläre, weshalb ein Coroutine-Kindfehler das Geschwister abbricht; ergänze einen Transform mit anderem Ergebnistyp.
- `./gradlew -PlockDependencies=true resolveJvmLocks` ausführen und nach Online-Auflösung mit `--offline` wiederholen. Lockfile-Diff prüfen; Fehler nicht durch unkontrolliertes Neuerzeugen verdecken.
- `docker compose up --build` ausführen; /health und /square/7 prüfen. Container anschließend stoppen.
- Native iOS-Simulator-Aufgabe an der Basis erfolgreich; Android-Debug-APK vorhanden. Installation, Rotation und grafischer Studio-Smoke-Test benötigen autorisierte Geräte bzw. Anzeigeumgebungen.
- Für die Abnahme exakten SHA, Befehl, Status und Ausgabe dokumentieren. Frühere Erfolge verifizieren keinen späteren Commit.
