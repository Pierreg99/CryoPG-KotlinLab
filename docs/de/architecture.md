# Architektur

[Start](../../README.de.md) · [English](../en/architecture.md)

Das Gradle-Stammprojekt verbindet zwölf Lernbereiche. JVM- und JS-Tests sind Standard. Android benötigt SDK 35 und die android-Property; iOS benötigt macOS und Xcode. Der gemeinsame Counter wird vom JS-Browserprojekt verwendet; Android und Desktop sind unabhängige Beispiele. Das Backend ist ein lokaler HTTP-Lerndienst. KI-Bots nutzen einen Offline-Adapter. Außer Web/Shared sind die Module bewusst entkoppelt.

## Architekturentscheidung

Kotlin 2.1.21, Gradle 8.9, JDK 17, AGP 8.7.3, Compile SDK 35: festgelegte Lernbasis, keine Behauptung neuester Versionen. Siehe [KMP-Kompatibilität](https://kotlinlang.org/docs/multiplatform/multiplatform-compatibility-guide.html) und [AGP-Hinweise](https://developer.android.com/build/releases/agp-8-7-0-release-notes). Installiertes Gradle verwenden; kein Wrapper-Binary enthalten. Upgrades nur mit erfolgreicher Testmatrix.

## Freigabekriterien

JVM-Unit-Tests, Node-Tests, Browser-Distribution, Android-Debug-APK, iOS-Simulator-Kompilierung, Dokumentationslinks. Gerätetests, signierte Releases, Schwachstellenprüfung und produktive Härtung bleiben separat. CI erst bei erfolgreichen Prüfungen als bestanden markieren.
