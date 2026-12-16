# Wave 05 — devices, UI and release
[Roadmap](README.md) · [Deutsch](wave-05-de.md) · [Evidence](../docs/wave-05-evidence.md)

- Android: use SDK 35 and an authorized device/emulator, then `./gradlew -Pandroid=true :android:connectedDebugAndroidTest`. Check rotation and activity recreation. A compiled test APK is not a device test.
- Studio: `xvfb-run -a ./gradlew -Pstudio=true -PstudioUi=true :studio:test --tests '*StudioUiTest'` on Linux; real display on other desktop systems.
- KMP: `./gradlew -PkmpLocks=true :multiplatform:resolveKmpJvmLocks --write-locks`, then repeat without --write-locks with --offline. Review and import only actual candidates.
- Release: verify APK SHA256 against the downloaded APK, record CI SHA, artifact ID and test reports; no signing or upload without approval.
- Phases 19, 20 and 60 verified at earlier commit. Phase 30 authored, device run pending. Phase 40 requires the complete target matrix.
