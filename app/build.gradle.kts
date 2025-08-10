plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)

    // Habilitar KSP (Kotlin Symbol Processing)
    id("com.google.devtools.ksp") version "2.0.21-1.0.25"  // O la versión más reciente
}

android {
    namespace = "com.example.useradso2025"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.useradso2025"
        minSdk = 36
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

    kotlinOptions {
        jvmTarget = "11"
    }

    buildFeatures {
        compose = true
    }
}

dependencies {
    // Dependencias de Room
    implementation("androidx.room:room-runtime:2.5.0") // O la versión más reciente
    ksp("androidx.room:room-compiler:2.5.0") // Usar KSP en lugar de kapt

    // Si estás usando Room con coroutines, añade esta dependencia
    implementation("androidx.room:room-ktx:2.5.0") // Opcional si usas coroutines

    // Dependencias de UI y Compose
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.graphics)
    implementation(libs.androidx.ui.tooling.preview)
    implementation(libs.androidx.material3)

    // Dependencias para pruebas
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.ui.test.junit4)
    debugImplementation(libs.androidx.ui.tooling)
    debugImplementation(libs.androidx.ui.test.manifest)

    // Para pruebas de Room (opcional)
    testImplementation(libs.room.testing)

    // Dependencia de ViewModel Compose (opcional)
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.9.2")
}
