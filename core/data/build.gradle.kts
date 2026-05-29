plugins {
    alias(libs.plugins.qdeal.androidLibrary)
    alias(libs.plugins.qdeal.hilt)
}

dependencies {
    implementation(projects.core.model)
    implementation(projects.core.common)
    implementation(projects.core.network)
}