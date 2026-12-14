# Architecture

[Home](../../README.md) · [Deutsch](../de/architecture.md)

The Gradle root composes twelve educational domains. JVM and JS checks are default; Android requires SDK 35 and the android property, and iOS requires macOS and Xcode. Shared Counter is consumed by the JS browser app; the Android and desktop counters are independent examples. The backend is a local HTTP learning service. AI bots use an offline adapter. Modules deliberately avoid cross-domain coupling except the web/shared dependency.

## Decision record

Kotlin 2.1.21, Gradle 8.9, JDK 17, AGP 8.7.3, compile SDK 35: a pinned teaching baseline, not a claim of latest releases. See the [KMP compatibility guide](https://kotlinlang.org/docs/multiplatform/multiplatform-compatibility-guide.html) and [AGP release notes](https://developer.android.com/build/releases/agp-8-7-0-release-notes). Use installed Gradle; no wrapper binary is bundled. Upgrade only with a passing matrix.

## Release gates

JVM unit tests, Node common tests, browser distribution, Android debug APK, iOS simulator compilation, documentation links. Device UI smoke tests, signed releases, dependency vulnerability review and production hardening remain separate. Do not mark CI green until checks succeed.
