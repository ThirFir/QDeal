package configurations

import constants.COMPILE_SDK
import constants.JAVA_COMPATIBILITY
import constants.MIN_SDK
import constants.MODULE_NAMESPACE
import extensions.android
import org.gradle.api.Project

fun Project.configureAndroidLibrary() {
    android {
        namespace = MODULE_NAMESPACE
        compileSdk = COMPILE_SDK

        defaultConfig {
            minSdk = MIN_SDK
            testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
            consumerProguardFiles("consumer-rules.pro")
        }

        buildTypes {
            getByName("release") {
                isMinifyEnabled = false
                proguardFiles(
                    getDefaultProguardFile("proguard-android-optimize.txt"),
                    "proguard-rules.pro",
                )
            }
        }

        compileOptions {
            sourceCompatibility = JAVA_COMPATIBILITY
            targetCompatibility = JAVA_COMPATIBILITY
        }

        buildFeatures {
            compose = true
        }
    }
}
