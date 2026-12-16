# Wave 05 evidence / Nachweise

Requested PR #13 head 11ab93147f1e1bbea5db8c34d75c1b3c353bd345 was merged before this mission. Main 58237bc3a3fee59e0148d16395115a20e8d8b013 has identical Git tree 4cff77554d2d970d721113e81d5be65e9c2011e3. New draft branch only; no merge.

[Baseline run 49448797434](https://github.com/Pierreg99/Kotlin-OM/actions/runs/49448797434):

| Job | ID | Result |
|---|---:|---|
| docs | 152216776495 | success |
| iOS | 152216776633 | success |
| JS | 152216776636 | success |
| JVM Windows | 152216776753 | success |
| Docker | 152216776775 | success; Gradle build and API smoke |
| Android | 152216776796 | failure; Maven Central HTTP 429 resolving Kotlin plugin POM/BOM |
| JVM Linux | 152216776873 | success; Kotlin core tests executed; committed nine JVM locks replayed online/offline and unchanged; Studio test and jar |

Previous Wave 03 Android APK artifact remains historic evidence, not a Wave 04 build. No Kotlin version change to address HTTP 429. Retry only once after 45 seconds for matching Maven Central 429; other failures propagate. New Android instrumentation APK compilation and application APK checksum gates, recreation and rotation tests for an authorized connected device, opt-in Studio UI check under Xvfb, KMP JVM lock generation and offline replay. KMP candidate not committed until actual artifact verified. Native/JS/npm dependencies still not covered by this lock. Existing nine locks unchanged.

Current Wave 05 CI, connected-device test, UI execution and KMP candidate generation: NOT_RUN at authoring. No production release, signed APK, physical device, or paid provider action claimed.

DE: Sechs Basisjobs bestanden; Android scheiterte an HTTP 429. Neue UI-/Geräteprüfungen, KMP-Locks und Release-Nachweise sind erst nach tatsächlichem Ergebnis abgenommen.
