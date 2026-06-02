package plugins

import configurations.configureApplication
import configurations.configureKotlinAndroid
import extensions.catalog
import extensions.implementation
import extensions.kotlinAndroid
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.dependencies

class ApplicationPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        target.run {
            pluginManager.apply("com.android.application")
            pluginManager.apply("org.jetbrains.kotlin.plugin.compose")

            configureKotlinAndroid()
            configureApplication()

            kotlinAndroid {
                compilerOptions {
                    freeCompilerArgs.add("-Xexplicit-backing-fields")
                }
            }

            dependencies {
                implementation(catalog.findLibrary("androidx-core-ktx").get())
            }
        }
    }
}
