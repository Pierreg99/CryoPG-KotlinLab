# Wave 06 — aligned toolchain and portfolio integration

Baseline 38587655af86aeeeb926af02bf92422aac6a3362; [main run 49731437918](https://github.com/Pierreg99/Kotlin-OM/actions/runs/49731437918). Android job 153198347973 failed applying Kotlin Android 2.5.0: Gradle version incompatible. Restore Android Kotlin plugin 2.1.21 to match JVM, JS, KMP and Compose compiler; align unused Android library plugin with application AGP 8.7.3. Keep Gradle 8.9, JDK 17, all existing locks. This is a rollback to the previously successful teaching baseline, not a current security or production certification.

Observed Linux JVM job 153198348163 succeeded including graphical StudioUiTest under Xvfb, KMP JVM lock generation and offline replay; candidate artifact 16969045854. JS, Windows JVM, Docker and docs succeeded. iOS was in progress at inspection. Candidate bytes must be independently verified before commit; native/JS locks and Android device execution remain open. No new CI pass claimed.

ProgrammingULTRA-OM is the independent hub; Kotlin-OM retains source ownership. No cross-repo writes from runtime or automated merge. All 100 phases remain evidence-gated.

DE: Kotlin-Android und AGP wieder auf gemeinsamen Stand gebracht. Grafischer Studio-Test und KMP-JVM-Lock-Replay am Basiscommit erfolgreich; Android-Gerätetests und neue CI noch nicht abgenommen.

## Imported KMP lock

Downloaded artifact 16969045854, ZIP SHA256 c160cc2810defcffe0e1bb5f0de0209ebcaadbf719f180cf0a1f1920fb6ae157 independently matched. Extracted gradle.lockfile Git blob 98a08b5382d9ef6e77e0b19ce345d9d8188b3e0f; created GitHub blob matched exactly. CI now replays checked-in JVM KMP lock online/offline without --write-locks. New revision not yet tested. Nine earlier JVM locks retained.
