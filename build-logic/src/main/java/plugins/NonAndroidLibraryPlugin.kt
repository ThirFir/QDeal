package plugins

import constants.JAVA_VERSION
import extensions.catalog
import extensions.implementation
import extensions.kotlin
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.dependencies

class NonAndroidLibraryPlugin: Plugin<Project> {

    override fun apply(target: Project) {
        target.run {
            pluginManager.run {
                apply("java-library")
                apply("org.jetbrains.kotlin.jvm")
            }

            kotlin {
                jvmToolchain(JAVA_VERSION)
            }

            dependencies {
                implementation(catalog.findLibrary("javax-inject").get())
            }
        }
    }
}