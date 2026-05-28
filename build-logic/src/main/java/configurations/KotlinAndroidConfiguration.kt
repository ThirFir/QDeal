package configurations

import constants.JAVA_VERSION
import constants.JVM_TARGET
import extensions.kotlinAndroid
import org.gradle.api.Project

fun Project.configureKotlinAndroid() {
    kotlinAndroid {
        jvmToolchain(JAVA_VERSION)

        compilerOptions {
            jvmTarget.set(JVM_TARGET)
        }
    }
}