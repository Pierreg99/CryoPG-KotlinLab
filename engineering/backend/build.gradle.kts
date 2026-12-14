plugins {
    kotlin("jvm")
    application
}
kotlin { jvmToolchain(17) }
dependencies {
    testImplementation(kotlin("test-junit5"))
    testRuntimeOnly("org.junit.platform:junit-platform-launcher:1.11.4")
    implementation("io.ktor:ktor-server-core:3.1.3")
    implementation("io.ktor:ktor-server-netty:3.1.3")
    testImplementation("io.ktor:ktor-server-test-host:3.1.3")
}
tasks.test { useJUnitPlatform() }
application { mainClass.set("it.cryopg.lab.backend.MainKt") }
