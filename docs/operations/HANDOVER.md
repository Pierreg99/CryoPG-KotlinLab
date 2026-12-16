# Handover / Betrieb und Wartung

[Handoff](HANDOFF.md) · [Progress](PROGRESS.md) · [Security](../../SECURITY.md) · [Agent contract](../../AGENTS.md)

Maintenance owner: repository maintainer; assignment to a person is not confirmed. / Verantwortung: Repository-Maintainer, keine persönliche Zuweisung bestätigt.

## Runbook / Betrieb

Prerequisites: JDK 17, Gradle wrapper 8.9, Android SDK 35 only when needed, macOS/Xcode for iOS. Use a disposable authorized checkout.

```sh
./gradlew -PlockDependencies=true jvmChecks
./gradlew webChecks
./gradlew -PkmpLocks=true :multiplatform:resolveKmpJvmLocks
python3 scripts/verify_docs.py
```

[Android and Studio exercises](../../masterclass/wave-05-en.md) · [DE](../../masterclass/wave-05-de.md) · [Studio](../../engineering/studio/README.md)

## Recovery / Wiederherstellung

Inspect exact job logs; retry only evidenced transient failures within existing limits. Do not regenerate locks to hide failures. Keep previous valid revisions, revert isolated defective patches by review. Use connected-device checks only on authorized hardware; no signing or production deployment without approval.

Known gaps: full phase acceptance, connected-device execution, native/JS dependency lock coverage, renderer/accessibility review of this cockpit. This documentation is not a service-level agreement or a release. Review [release evidence](../release-evidence.md) and [plan](PLAN.md) before approval.
