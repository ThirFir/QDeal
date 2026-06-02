package plugins

import configurations.configureAndroidLibrary
import extensions.kotlinAndroid
import org.gradle.api.Plugin
import org.gradle.api.Project

class AndroidLibraryPlugin: Plugin<Project> {

    override fun apply(target: Project) {
        target.run {
            pluginManager.run {
                apply("com.android.library")
                apply("org.jetbrains.kotlin.plugin.serialization")
                apply("com.google.devtools.ksp")
            }

            configureAndroidLibrary()

            kotlinAndroid {
                compilerOptions {
                    freeCompilerArgs.add("-Xexplicit-backing-fields")
                }
            }
        }
    }
}
