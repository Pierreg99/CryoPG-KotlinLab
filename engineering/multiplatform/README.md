# Multiplatform / Multiplattform

[Home](../../README.md) · [Deutsch](../../README.de.md)

Shared JVM/JS/iOS domain model. / Gemeinsames JVM/JS/iOS-Domänenmodell.

## Run / Ausführen

```sh
gradle :multiplatform:jvmTest :multiplatform:jsNodeTest
```

Optional macOS/Xcode target: gradle -Pios=true :multiplatform:compileKotlinIosSimulatorArm64. / Optionales iOS-Ziel unter macOS/Xcode. No iOS app shell.

## Exercise / Übung

Extend one behavior, add a failing test first, then make it pass. / Erweitere ein Verhalten, schreibe zuerst einen fehlschlagenden Test und bringe ihn zum Bestehen.
