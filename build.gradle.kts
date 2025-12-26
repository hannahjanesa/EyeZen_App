// Top-level build.gradle.kts
plugins {
    id("com.android.application") version "8.6.1" apply false
    id("org.jetbrains.kotlin.android") version "1.9.25" apply false
    id("org.jetbrains.kotlin.kapt") version "1.9.25" apply false
}

buildscript {
    repositories {
        google()
        mavenCentral()
    }
    dependencies {
        // Firebase Gradle plugin
        classpath("com.google.gms:google-services:4.4.4")
    }
}

tasks.register("clean", Delete::class) {
    delete(rootProject.buildDir)
}
