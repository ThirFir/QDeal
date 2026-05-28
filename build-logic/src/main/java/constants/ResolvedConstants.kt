package constants

import extensions.moduleNamespace
import extensions.versionInt
import extensions.versionString
import org.gradle.api.JavaVersion
import org.gradle.api.Project
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

val Project.JAVA_VERSION get() = versionInt("javaVersion")
val JAVA_COMPATIBILITY = JavaVersion.VERSION_17
val JVM_TARGET = JvmTarget.JVM_17

val Project.APPLICATION_ID get() = versionString("applicationId")
val Project.MODULE_NAMESPACE get() = moduleNamespace
val Project.MIN_SDK get() = versionInt("minSdk")
val Project.COMPILE_SDK get() = versionInt("compileSdk")
val Project.TARGET_SDK get() = versionInt("targetSdk")

private val Project.MAJOR_VERSION get() = versionInt("majorVersion")
private val Project.MINOR_VERSION get() = versionInt("minorVersion")
private val Project.PATCH_VERSION get() = versionInt("patchVersion")
private val Project.BUILD_VERSION get() = versionInt("buildVersion")
val Project.VERSION_CODE get() = (MAJOR_VERSION * 100000) + (MINOR_VERSION * 1000) + (PATCH_VERSION * 10) + BUILD_VERSION
val Project.VERSION_NAME get() = "$MAJOR_VERSION.$MINOR_VERSION.$PATCH_VERSION"