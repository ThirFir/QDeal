package configurations

import constants.APPLICATION_ID
import constants.COMPILE_SDK
import constants.JAVA_COMPATIBILITY
import constants.MIN_SDK
import constants.MODULE_NAMESPACE
import constants.TARGET_SDK
import constants.VERSION_CODE
import constants.VERSION_NAME
import extensions.application
import org.gradle.api.Project

fun Project.configureApplication() {
    application {
        namespace = MODULE_NAMESPACE
        compileSdk = COMPILE_SDK

        defaultConfig {
            applicationId = APPLICATION_ID
            minSdk = MIN_SDK
            targetSdk = TARGET_SDK
            versionCode = VERSION_CODE
            versionName = VERSION_NAME
        }

        packaging {
            resources {
                excludes += "/META-INF/{AL2.0,LGPL2.1}"
            }
        }

        buildTypes {
            getByName("release") {
                isMinifyEnabled = false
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