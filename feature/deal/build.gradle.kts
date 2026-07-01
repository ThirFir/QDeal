plugins {
    alias(libs.plugins.qdeal.androidLibrary)
    alias(libs.plugins.qdeal.hilt)
    alias(libs.plugins.qdeal.compose)
}

dependencies {
    implementation(projects.core.model)
    implementation(projects.core.common)
    implementation(projects.core.designsystem)
    implementation(projects.core.data)
    implementation(projects.core.domain)
    implementation(projects.core.ui)

    implementation(libs.coil.compose)
    implementation(libs.coil.network.okhttp)
}