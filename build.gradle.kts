plugins { base }
allprojects {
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
