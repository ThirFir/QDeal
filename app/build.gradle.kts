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
}