plugins {
    kotlin("jvm")
    application
}
kotlin { jvmToolchain(17) }
dependencies {
    implementation(project(":multiplatform"))
    testImplementation(kotlin("test-junit5"))
    testRuntimeOnly("org.junit.platform:junit-platform-launcher:1.11.4")
    
}
tasks.test { useJUnitPlatform() }
application { mainClass.set("it.cryopg.lab.desktop.MainKt") }
