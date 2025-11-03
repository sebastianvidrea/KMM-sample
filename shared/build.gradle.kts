import org.jetbrains.kotlin.gradle.tasks.KotlinCompile

plugins {
    kotlin("multiplatform")
}

kotlin {
    // iOS targets
    iosArm64 {
        binaries.framework {
            baseName = "shared"
            isStatic = true
        }
    }

    iosX64 {
        binaries.framework {
            baseName = "shared"
            isStatic = true
        }
    }

    iosSimulatorArm64 {
        binaries.framework {
            baseName = "shared"
            isStatic = true
        }
    }

    // JVM target with Java support
    jvm {
        withJava()
        compilations.all {
            kotlinOptions.jvmTarget = "11"
        }
    }

    sourceSets {
        val commonMain by getting {
            dependencies {
                implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.7.3")
            }
        }

        val jvmMain by getting {
            dependencies {
                // Dependencies for JVM
            }
        }

        val iosArm64Main by getting
        val iosX64Main by getting
        val iosSimulatorArm64Main by getting
        val iosMain by creating {
            dependsOn(commonMain)
            iosArm64Main.dependsOn(this)
            iosX64Main.dependsOn(this)
            iosSimulatorArm64Main.dependsOn(this)
        }
    }
}

// Configure Java compilation for the Java library
tasks {
    val compileJava by getting(JavaCompile::class) {
        sourceCompatibility = "11"
        targetCompatibility = "11"
    }

    // Ensure Java is compiled before Kotlin on JVM
    withType<KotlinCompile> {
        dependsOn(compileJava)
    }
}

// Add Java source directory
java {
    sourceSets["main"].java.srcDir("src/javaLib/java")
}
