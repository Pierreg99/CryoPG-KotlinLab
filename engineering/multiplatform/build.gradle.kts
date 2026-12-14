plugins { kotlin("multiplatform") }
kotlin {
    jvmToolchain(17)
    jvm()
    js(IR) { nodejs(); browser() }
    if (providers.gradleProperty("ios").orNull == "true") {
        iosArm64()
        iosSimulatorArm64()
    }
    sourceSets {
        commonTest.dependencies { implementation(kotlin("test")) }
    }
}
