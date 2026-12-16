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

/* Generate only the KMP JVM candidate; native, JS and npm lock coverage remain separate. */
if (providers.gradleProperty("kmpLocks").orNull == "true") {
    val names = listOf("jvmCompileClasspath", "jvmRuntimeClasspath", "jvmTestCompileClasspath", "jvmTestRuntimeClasspath")
    dependencyLocking { lockMode.set(LockMode.STRICT) }
    configurations.configureEach {
        if (name in names) resolutionStrategy.activateDependencyLocking()
    }
    tasks.register("resolveKmpJvmLocks") {
        group = "verification"
        doLast {
            names.forEach { name ->
                val cfg = configurations.getByName(name)
                check(cfg.isCanBeResolved) { "Not resolvable: $name" }
                cfg.resolve()
            }
        }
    }
}
