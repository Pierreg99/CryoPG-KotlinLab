# Delivery plan / Entwicklungsplan

[Progress](PROGRESS.md) · [Roadmap](../../masterclass/README.md) · [Handoff](HANDOFF.md)

Work in bounded sequential waves; at most two development tasks. / Begrenzte Etappen, höchstens zwei Entwicklungsaufgaben. Keep the 100-phase ledger authoritative. No schedule or background task is implied.

| Priority | Scope | Acceptance |
|---|---|---|
| P0 | Current CI and reviewed dependencies | Exact HEAD, seven job receipts; preserve ten lockfiles; review version compatibility |
| P1 | Android connected-device rotation and recreation; phase 30 | Actual authorized emulator/device run, test report and APK hash |
| P1 | Target matrix, phase 40 | JVM/JS/iOS/Android/Studio evidence, document unsupported targets |
| P2 | Backend extension, phase 50 | Valid/invalid HTTP requests, contract regression |
| P2 | Benchmark methodology, phase 80 | Warmup, repeatable inputs, environment and distributions; no synthetic speed claims |
| P3 | Provider exercise, phase 70 | Explicit credentials, scope and budget approval; offline fallback; otherwise BLOCKED |
| P3 | Review and release, phases 98/100 | Reviewed diff, provenance, all required checks, manual approval; no automatic merge/release |

Re-evaluate the 88 unaccepted phases against their individual evidence. Promote only scoped verified records; document skipped and missing checks. / Fehlende Nachweise bleiben offen.
