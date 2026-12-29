buildscript {
    dependencies {
        classpath("com.android.tools.build:gradle:8.5.0")
        classpath("org.jetbrains.kotlin:kotlin-gradle-plugin:2.0.20")
    }
}

plugins {
    id("com.android.application") apply false
    id("org.jetbrains.kotlin.android") apply false
}

allprojects {
    configurations.matchAll {
        it.resolutionStrategy.eachDependency { details ->
            if (details.requested.group == "androidx.compose.compiler") {
                details.useTarget("androidx.compose.compiler:compiler:1.6.8")
            }
        }
    }
}

tasks.register("clean", Delete) {
    delete(rootProject.buildDir)
}
