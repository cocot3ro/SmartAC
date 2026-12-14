import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidMultiplatformLibrary)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
    alias(libs.plugins.koin.compiler)
}

kotlin {
    listOf(
        iosArm64(),
        iosSimulatorArm64()
    ).forEach { iosTarget ->
        iosTarget.binaries.framework {
            baseName = "Shared"
            isStatic = true
        }
    }

    android {
        namespace = "dev.cocot3ro.smartac.app.shared"
        compileSdk {
            libs.versions.android.compileSdk.get().split(".")
                .let { list: List<String> ->
                    list[0].toInt() to list.getOrElse(index = 1, defaultValue = { "0" }).toInt()
                }
                .let { (release: Int, minorApiLevel: Int) ->
                    this.version = release(release) {
                        this.minorApiLevel = minorApiLevel
                    }
                }
        }
        minSdk = libs.versions.android.minSdk.get().toInt()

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
        commonMain.dependencies {
            api(projects.appShared)
            api(projects.clientShared)

            implementation(libs.compose.runtime)
            implementation(libs.compose.foundation)
            implementation(libs.compose.material3)
            implementation(libs.compose.ui)
            implementation(libs.compose.components.resources)
            implementation(libs.compose.uiToolingPreview)
            implementation(libs.androidx.lifecycle.process)
            implementation(libs.androidx.lifecycle.viewmodelCompose)
            implementation(libs.androidx.lifecycle.runtimeCompose)

            implementation(ktorLibs.client.core)
            implementation(ktorLibs.client.logging)
            implementation(ktorLibs.client.contentNegotiation)
            implementation(ktorLibs.client.resources)
            implementation(ktorLibs.client.websockets)

            implementation(project.dependencies.platform(libs.koin.bom))
            implementation(libs.bundles.koin.client)

            implementation(libs.ksafe)
            implementation(libs.ksafe.compose)

            implementation(libs.bundles.voyager)
        }

        commonTest.dependencies {
            implementation(libs.kotlin.test)
        }

        androidMain.dependencies {
            implementation(libs.compose.uiToolingPreview)
            implementation(ktorLibs.client.okhttp)
            implementation(libs.compose.uiTooling)
            implementation(libs.koin.android)
        }

        iosMain.dependencies {

        }
    }
}

dependencies {
    androidRuntimeClasspath(libs.compose.uiTooling)
}
