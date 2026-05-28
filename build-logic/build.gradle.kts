plugins {
    `kotlin-dsl`
}

dependencies {
    compileOnly(libs.android.gradlePlugin)
    compileOnly(libs.kotlin.gradlePlugin)
    compileOnly(libs.ksp.gradlePlugin)
}

gradlePlugin {
    plugins {
        register("applicationPlugin") {
            id = "com.thirfir.qdeal.plugin.application"
            implementationClass = "plugins.ApplicationPlugin"
        }
        register("androidLibraryPlugin") {
            id = "com.thirfir.qdeal.plugin.androidLibrary"
            implementationClass = "plugins.AndroidLibraryPlugin"
        }
        register("nonAndroidLibraryPlugin") {
            id = "com.thirfir.qdeal.plugin.nonAndroidLibrary"
            implementationClass = "plugins.NonAndroidLibraryPlugin"
        }
        register("composePlugin") {
            id = "com.thirfir.qdeal.plugin.compose"
            implementationClass = "plugins.ComposePlugin"
        }
        register("hiltPlugin") {
            id = "com.thirfir.qdeal.plugin.hilt"
            implementationClass = "plugins.HiltPlugin"
        }
    }
}