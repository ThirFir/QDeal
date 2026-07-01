plugins {
    alias(libs.plugins.qdeal.nonAndroidLibrary)
    alias(libs.plugins.kotlin.serialization)
}

dependencies {
    implementation(libs.kotlinx.serialization.core)
}
