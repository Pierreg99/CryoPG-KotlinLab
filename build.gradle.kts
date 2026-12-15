plugins { base }
allprojects {
    // Kotlin 2.1 JS tooling may add temporary Node/Yarn repositories.
    repositories { google(); mavenCentral() }
    group = "it.cryopg.kotlinlab"
    version = "0.1.0-SNAPSHOT"
}
tasks.register("jvmChecks") {
    group = "verification"
    dependsOn(":kotlin-core:test", ":backend:test", ":desktop:test", ":data:test", ":ai-bots:test", ":games:test", ":security:test", ":testing:test", ":devops:test", ":multiplatform:jvmTest")
}
tasks.register("webChecks") {
    group = "verification"
    dependsOn(":multiplatform:jsNodeTest", ":web:jsBrowserDistribution")
}

/* Scope lock generation to the nine JVM examples, not untested native/JS configurations. */
val jvmLockProjects = listOf("kotlin-core", "backend", "desktop", "data", "ai-bots", "games", "security", "testing", "devops")
if (providers.gradleProperty("lockDependencies").orNull == "true") {
    jvmLockProjects.forEach { name ->
        project(":$name") {
            dependencyLocking {
                lockMode.set(LockMode.STRICT)
            }
            configurations.configureEach {
                if (name in setOf("compileClasspath", "runtimeClasspath", "testCompileClasspath", "testRuntimeClasspath")) {
                    resolutionStrategy.activateDependencyLocking()
                }
            }
            tasks.register("resolveJvmLocks") {
                group = "verification"
                doLast {
                    listOf("compileClasspath", "runtimeClasspath", "testCompileClasspath", "testRuntimeClasspath").forEach {
                        configurations.getByName(it).resolve()
                    }
                }
            }
        }
    }
    tasks.register("resolveJvmLocks") {
        dependsOn(jvmLockProjects.map { ":$it:resolveJvmLocks" })
    }
}
