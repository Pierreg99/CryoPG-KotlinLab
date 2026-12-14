plugins {
    kotlin("jvm")
    application
}
kotlin { jvmToolchain(17) }
dependencies {
    testImplementation(kotlin("test-junit5"))
    testRuntimeOnly("org.junit.platform:junit-platform-launcher:1.11.4")
    implementation("org.xerial:sqlite-jdbc:3.49.1.0")
}
tasks.test { useJUnitPlatform() }
application { mainClass.set("it.cryopg.lab.data.MainKt") }
