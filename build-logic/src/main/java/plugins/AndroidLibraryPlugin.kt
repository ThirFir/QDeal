package plugins

import configurations.configureAndroidLibrary
import extensions.catalog
import extensions.implementation
import extensions.kotlinAndroid
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.dependencies

class AndroidLibraryPlugin: Plugin<Project> {

    override fun apply(target: Project) {
        target.run {
            pluginManager.run {
                apply("com.android.library")
                apply("org.jetbrains.kotlin.plugin.serialization")
                apply("com.google.devtools.ksp")
            }

            configureAndroidLibrary()

            dependencies {
                implementation(catalog.findLibrary("kotlinx-coroutines-android").get())
            }

            kotlinAndroid {
                compilerOptions {
                    freeCompilerArgs.add("-Xexplicit-backing-fields")
                }
            }
        }
    }
}
