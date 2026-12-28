import com.android.build.api.dsl.Packaging
import org.jetbrains.kotlin.gradle.dsl.JvmTarget


plugins {
    id("com.android.application")
    id("kotlin-parcelize")
    id("dagger.hilt.android.plugin")
    id("androidx.navigation.safeargs.kotlin")
    id("com.google.devtools.ksp")
    id("org.jetbrains.kotlin.plugin.compose")
    id("org.jetbrains.kotlin.plugin.serialization")
    id("androidx.room")
    alias(libs.plugins.detekt)
}


android {
    compileSdk = 37
    defaultConfig {
        applicationId = "gr.pchasapis.moviedb"
        minSdk = 26
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"

        javaCompileOptions {
            annotationProcessorOptions {
                arguments += mapOf(
                    "room.schemaLocation" to "$projectDir/schemas",
                    "room.incremental" to "true",
                    "room.expandProjection" to "true"
                )
            }
        }
        vectorDrawables {
            useSupportLibrary = true
        }
    }
    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
        }
    }

    buildFeatures {
        viewBinding = true
        compose = true
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17

     }

    kotlin {
        compilerOptions {
            jvmTarget = JvmTarget.JVM_17
        }
    }

    testOptions {
        unitTests {
            isReturnDefaultValues = true
            isIncludeAndroidResources = true
        }
    }

    namespace = "gr.pchasapis.moviedb"

    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }

    room {
        schemaDirectory("$projectDir/schemas")
    }

}

detekt {
    toolVersion = libs.versions.detekt.get()
    config.setFrom(files("$rootDir/config/detekt/detekt.yml"))
    buildUponDefaultConfig = true
    autoCorrect = true
    allRules = false
    parallel = true
}

dependencies {
    implementation(fileTree(mapOf("dir" to "libs", "include" to listOf("*.jar"))))

    implementation(libs.symbol.processing.api)

    // Android Libraries
    implementation(libs.kotlin.stdlib.jdk7)
    implementation(libs.kotlin.serialization)
    implementation(libs.constraintlayout)
    implementation(libs.core.ktx)
    implementation(libs.material)
    implementation(libs.lifecycle.runtime.ktx)
    implementation(libs.lifecycle.livedata.ktx)
    implementation(libs.lifecycle.viewmodel.ktx)
    implementation(libs.lifecycle.compose.ktx)
    implementation(libs.lifecycle.viewmodel.compose.ktx)
    implementation(libs.fragment.ktx)
    implementation(libs.activity.compose)

    implementation(libs.paging.runtime.ktx)
    implementation(libs.compose.paging)
    // Logging
    implementation(libs.timber)
    // Dialogs
    implementation(libs.dialogCore)

    implementation(libs.kotlinx.coroutines.android)
    implementation(libs.kotlinx.collections.immutable)
    // Network
    implementation(libs.retrofit)
    implementation(libs.retrofit.kotlin.serialize)
    implementation(libs.logging.interceptor)
    // Room components
    implementation(libs.room.runtime)
    implementation(libs.room.ktx)
    implementation(libs.room.paging)
    ksp(libs.room.runtime.ksp)

    implementation(libs.ui.graphics)
    androidTestImplementation(platform(libs.compose.bom))
    androidTestImplementation(libs.ui.test.junit4)
    debugImplementation(libs.ui.test.manifest)
    // Image Handling
    implementation(libs.picasso)
    implementation(libs.coil.compose)

    // ViewPager2
    implementation(libs.viewpager2)
    // Hilt
    implementation(libs.hilt.android)
    ksp(libs.hilt.ksp.android)

    implementation(libs.hilt.navigation.compose)

    implementation(libs.navigation.fragment.ktx)
    implementation(libs.navigation.ui.ktx)

    // Compose
    implementation(libs.androidx.animation.graphics)
    // Integration with activities
    implementation(platform(libs.compose.bom))
    // Compose Material Design
    implementation(libs.androidx.material3)
    // Animations
    implementation(libs.androidx.animation)
    // Tooling support (Previews, etc.)
    implementation(libs.androidx.material.icons.extended)
    implementation(libs.androidx.runtime.livedata)

    implementation(libs.androidx.navigation3.runtime)
    implementation(libs.androidx.navigation3.ui)
    implementation(libs.androidx.lifecycle.viewmodel.navigation3)
    implementation(libs.androidx.navigationevent.compose)
    implementation(libs.androidx.material3.adaptive.navigation.suite.android)

    // Compose view model
    implementation(libs.androidx.ui)
    debugImplementation(libs.androidx.ui.tooling)
    implementation(libs.androidx.ui.tooling.preview)

    detektPlugins(libs.detekt.compose)
    detektPlugins(libs.detekt.format)
    detektPlugins(libs.detekt.rulesLibraries)

    testImplementation(libs.junit)
    testImplementation(libs.mockito.kotlin)
    testImplementation(libs.robolectric)
    testImplementation(libs.androidx.core.test)
    testImplementation(libs.kotlinx.coroutines.test)
}