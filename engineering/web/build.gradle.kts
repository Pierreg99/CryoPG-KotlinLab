plugins { kotlin("multiplatform") }
kotlin {
    js(IR) {
        browser()
        binaries.executable()
    }
    sourceSets {
        jsMain.dependencies { implementation(project(":multiplatform")) }
    }
}
