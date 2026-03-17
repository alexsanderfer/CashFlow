/*
 * Copyright (c) 2025. Created by Alexsander at 11/2. All rights reserved.
 * GitHub: https://github.com/alexsanderfer/
 * Portfolio: https://alexsanderfer.netlify.app/
 */

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.kotlin.serialization)
    id("kotlin-parcelize")
    id("com.google.devtools.ksp") version "2.3.5"
}

android {
    namespace = "io.alexsander.cashflow"
    compileSdk = 36

    defaultConfig {
        applicationId = "io.alexsander.cashflow"
        minSdk = 33
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

    kotlin {
        compilerOptions {
            jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_11)
        }
    }

    buildFeatures {
        compose = true
        buildConfig = true
    }
}

dependencies {
    // Navigation Compose
    implementation(libs.androidx.navigation.compose)

    // SERIALIZATION
    implementation(libs.kotlinx.serialization.json)

    // Compose Color Picker
    implementation(libs.compose.color.picker)

    // adds all APIs (recommended for bootstrapping new projects)
    implementation(libs.composeunstyled)

    // adds theming APIs
    implementation(libs.composeunstyled.theming)

    // adds component primitives for building components
    implementation(libs.composeunstyled.primitives)

    // adds themes for native look and feel
    implementation(libs.composeunstyled.platformtheme)

    // Fake Data
    implementation(libs.kotlin.faker)

    // Room Local Database
    implementation(libs.androidx.room.runtime)

    // KSP & Dagger
    ksp(libs.google.dagger.compiler)
    annotationProcessor(libs.google.dagger.compiler)

    implementation(libs.charty)

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.material.icons.extended)
    implementation(libs.androidx.compose.material.icons.core)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    debugImplementation(libs.androidx.compose.ui.tooling)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
}
