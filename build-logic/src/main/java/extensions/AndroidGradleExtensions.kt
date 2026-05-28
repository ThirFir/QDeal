package extensions

import com.android.build.api.dsl.ApplicationExtension
import com.android.build.api.dsl.LibraryExtension
import org.gradle.api.Project
import org.gradle.api.artifacts.VersionCatalog
import org.gradle.api.artifacts.VersionCatalogsExtension
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.getByType
import org.jetbrains.kotlin.gradle.dsl.KotlinAndroidProjectExtension
import org.jetbrains.kotlin.gradle.dsl.KotlinProjectExtension

val Project.catalog: VersionCatalog
    get() = extensions.getByType<VersionCatalogsExtension>().named("libs")

fun Project.versionInt(alias: String): Int =
    catalog
        .findVersion(alias)
        .get()
        .requiredVersion
        .toInt()

fun Project.versionString(alias: String): String =
    catalog
        .findVersion(alias)
        .get()
        .requiredVersion

val Project.moduleNamespace: String
    get() =
        "com.thirfir." +
                path
                    .removePrefix(":")
                    .split(":")
                    .joinToString(".") { segment -> segment.replace("-", "") }

fun Project.application(configure: ApplicationExtension.() -> Unit) {
    extensions.configure<ApplicationExtension>(configure)
}

fun Project.android(configure: LibraryExtension.() -> Unit) {
    extensions.configure<LibraryExtension>(configure)
}

fun Project.kotlinAndroid(configure: KotlinAndroidProjectExtension.() -> Unit) {
    extensions.configure<KotlinAndroidProjectExtension>(configure)
}

internal fun Project.kotlin(configure: KotlinProjectExtension.() -> Unit) {
    extensions.configure<KotlinProjectExtension>(configure)
}