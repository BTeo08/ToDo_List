// Top-level build file where you can add configuration options common to all sub-projects/modules.
buildscript {
    configurations.configureEach {
        resolutionStrategy {
            force("com.squareup:javapoet:1.13.0")
        }
    }
}

plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.android) apply false
    alias(libs.plugins.kotlin.compose) apply false
    id("com.google.gms.google-services") version "4.4.4" apply false
}

// Force a stable JavaPoet version to avoid runtime conflicts in Gradle/annotation processors
subprojects {
    configurations.configureEach {
        resolutionStrategy {
            // Force a modern JavaPoet version that provides the expected API
            force("com.squareup:javapoet:1.13.0")
        }
    }
}
