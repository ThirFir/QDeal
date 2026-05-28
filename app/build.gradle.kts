plugins {
    alias(libs.plugins.qdeal.application)
    alias(libs.plugins.qdeal.compose)
}

dependencies {
    implementation(projects.core.designsystem)
}