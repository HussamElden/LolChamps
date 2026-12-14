import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidMultiplatformLibrary)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
    alias(libs.plugins.ktlintGradle)
}

kotlin {
    listOf(
        iosArm64(),
        iosSimulatorArm64(),
    ).forEach { iosTarget ->
        iosTarget.binaries.framework {
            baseName = "Shared"
            isStatic = true
        }
    }

    android {
        namespace = "com.example.lolchamps.shared"
        compileSdk =
            libs.versions.android.compileSdk
                .get()
                .toInt()
        minSdk =
            libs.versions.android.minSdk
                .get()
                .toInt()

        compilerOptions {
            jvmTarget = JvmTarget.JVM_11
        }
        androidResources {
            enable = true
        }
        withHostTest {
            isIncludeAndroidResources = true
        }
        withDeviceTestBuilder {
            sourceSetTreeName = "test"
        }.configure {
            instrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        }
    }

    sourceSets {
        androidMain.dependencies {
            implementation(libs.compose.uiToolingPreview)
            implementation(libs.compose.uiTooling)
            implementation(libs.ktor.client.okhttp)
        }
        commonMain.dependencies {
            implementation(project(":feature:champions:presentation"))
            implementation(project(":feature:champions:data"))

            implementation(libs.compose.runtime)
            implementation(libs.compose.foundation)
            implementation(libs.compose.material3)
            implementation(libs.compose.ui)
            implementation(libs.compose.components.resources)
            implementation(libs.compose.uiToolingPreview)
            implementation(libs.androidx.lifecycle.viewmodelCompose)
            implementation(libs.androidx.lifecycle.runtimeCompose)
            implementation(libs.coil.compose)
            implementation(libs.coil.network.ktor3)

            implementation(project.dependencies.platform(libs.koin.bom))
            implementation(libs.koin.core)
            implementation(libs.koin.compose)
        }
        commonTest.dependencies {
            implementation(libs.kotlin.test)
        }
        iosMain.dependencies {
            implementation(libs.ktor.client.darwin)
        }
    }
}

dependencies {
    androidRuntimeClasspath(libs.compose.uiTooling)
}

// Compose Multiplatform injects generated resource-accessor code directly into these
// main source sets, and ktlint-gradle's exclude mechanisms don't reliably filter it out
// (see https://github.com/JLLeitschuh/ktlint-gradle/issues/579 and #724). Disabling
// ktlint on these specific tasks rather than fighting that; shared's hand-written code
// is boilerplate only, the real app logic lives in the feature modules.
val ktlintTasksDisabledForGeneratedSources =
    setOf(
        "ktlintCommonMainSourceSetCheck",
        "ktlintAndroidMainSourceSetCheck",
        "ktlintIosArm64MainSourceSetCheck",
        "ktlintIosSimulatorArm64MainSourceSetCheck",
        "ktlintCommonMainSourceSetFormat",
        "ktlintAndroidMainSourceSetFormat",
        "ktlintIosArm64MainSourceSetFormat",
        "ktlintIosSimulatorArm64MainSourceSetFormat",
    )
tasks.matching { it.name in ktlintTasksDisabledForGeneratedSources }.configureEach {
    enabled = false
}
