plugins {
    // Kotlin Multiplatform plugin
    kotlin("multiplatform") version "2.0.21" apply false
}

tasks.register("clean", Delete::class) {
    delete(rootProject.layout.buildDirectory)
}
