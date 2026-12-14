plugins {
    kotlin("jvm")
    application
}
kotlin { jvmToolchain(17) }
dependencies {
    testImplementation(kotlin("test-junit5"))
    testRuntimeOnly("org.junit.platform:junit-platform-launcher:1.11.4")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.10.2")
}
tasks.test { useJUnitPlatform() }
application { mainClass.set("it.cryopg.lab.kotlincore.MainKt") }
