plugins {
    alias(libs.plugins.qdeal.androidLibrary)
    alias(libs.plugins.qdeal.hilt)
}

dependencies {
    implementation(libs.kotlinx.serialization.json)
    implementation(libs.jsoup)
}
