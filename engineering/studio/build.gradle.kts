plugins {
    kotlin("jvm")
    id("org.jetbrains.compose")
    id("org.jetbrains.kotlin.plugin.compose")
}
kotlin { jvmToolchain(17) }
dependencies {
    implementation(compose.desktop.currentOs)
    implementation(compose.material3)
    implementation(project(":multiplatform"))
    testImplementation(kotlin("test-junit5"))
    testRuntimeOnly("org.junit.platform:junit-platform-launcher:1.11.4")
}
tasks.test { useJUnitPlatform() }
compose.desktop {
    application {
        mainClass = "it.cryopg.lab.studio.MainKt"
    }
}

/* UI checks are opt-in: the standard headless state tests remain unchanged. */
if (providers.gradleProperty("studioUi").orNull == "true") {
    kotlin.sourceSets.named("test") { kotlin.srcDir("src/uiTest/kotlin") }
    dependencies {
        testImplementation("org.jetbrains.compose.ui:ui-test-junit4:1.8.2")
        testImplementation("junit:junit:4.13.2")
        testRuntimeOnly("org.junit.vintage:junit-vintage-engine:5.11.4")
    }
}
