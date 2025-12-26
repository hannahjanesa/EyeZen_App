pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.PREFER_SETTINGS) // important!
    repositories {
        google()
        mavenCentral()
        maven { url = uri("https://jitpack.io") } // Calendar
    }
}

rootProject.name = "EyeZen"
include(":app")
