pluginManagement {
    repositories { mavenCentral(); google(); gradlePluginPortal() }
    plugins {
        kotlin("jvm") version "2.1.21"
        kotlin("multiplatform") version "2.1.21"
        kotlin("js") version "2.1.21"
        id("org.jetbrains.kotlin.android") version "2.1.21"
        id("org.jetbrains.kotlin.plugin.compose") version "2.1.21"
        id("org.jetbrains.compose") version "1.8.2"
        id("com.android.application") version "8.7.3"
        id("com.android.library") version "8.7.3"
    }
}
rootProject.name = "CryoPG-KotlinLab"
include(":kotlin-core")
project(":kotlin-core").projectDir = file("engineering/kotlin-core")
include(":backend")
project(":backend").projectDir = file("engineering/backend")
include(":desktop")
project(":desktop").projectDir = file("engineering/desktop")
include(":data")
project(":data").projectDir = file("engineering/data")
include(":ai-bots")
project(":ai-bots").projectDir = file("engineering/ai-bots")
include(":games")
project(":games").projectDir = file("engineering/games")
include(":security")
project(":security").projectDir = file("engineering/security")
include(":testing")
project(":testing").projectDir = file("engineering/testing")
include(":devops")
project(":devops").projectDir = file("engineering/devops")
include(":multiplatform")
project(":multiplatform").projectDir = file("engineering/multiplatform")
include(":web")
project(":web").projectDir = file("engineering/web")
if (providers.gradleProperty("android").orNull == "true") {
    include(":android")
    project(":android").projectDir = file("engineering/android")
}

if (providers.gradleProperty("studio").orNull == "true") {
    include(":studio")
    project(":studio").projectDir = file("engineering/studio")
}
