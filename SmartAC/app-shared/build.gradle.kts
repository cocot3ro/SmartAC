import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.kotlin.serialization)
    alias(libs.plugins.androidMultiplatformLibrary)
}

kotlin {
    iosArm64()
    iosSimulatorArm64()

    jvm()

    android {
        namespace = "dev.cocot3ro.smartac.app_shared"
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
    }

    sourceSets {
        commonMain.dependencies {
            api(projects.core)

            implementation(libs.kotlinx.serialization.core)

            implementation(ktorLibs.serialization.kotlinx.json)
            implementation(ktorLibs.resources)
        }


        commonTest.dependencies {
            implementation(libs.kotlin.test)
        }
    }
}
