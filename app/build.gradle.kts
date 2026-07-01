plugins {
    alias(libs.plugins.qdeal.application)
    alias(libs.plugins.qdeal.compose)
    alias(libs.plugins.qdeal.hilt)
}

dependencies {
    implementation(projects.core.designsystem)
    implementation(projects.core.model)
    implementation(projects.core.common)
    implementation(projects.core.data)
    implementation(projects.core.network)

    implementation(projects.feature.deal)

    implementation(libs.androidx.navigation3.runtime)
    implementation(libs.androidx.navigation3.ui)
    implementation(libs.androidx.lifecycle.viewmodel.navigation3)
    implementation(libs.kotlinx.serialization.core)
}