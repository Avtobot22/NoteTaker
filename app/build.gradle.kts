plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.kotlin.serialization)
    alias(libs.plugins.google.devtools.ksp)
}

android {
    namespace = "com.app.notetaker"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.app.notetaker"
        minSdk = 24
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

    ksp {
        arg("room.schemaLocation", "$projectDir/schemas")
    }

}

dependencies {
    configurations.all {
        exclude(group = "com.intellij", module = "annotations")
    }

    //Room
    implementation(libs.androidx.room.runtime)
    implementation(libs.androidx.room.ktx)
    implementation(libs.androidx.room.compiler)
    ksp(libs.androidx.room.compiler)

    // Koin: Библиотека для внедрения зависимостей (Dependency Injection).
    // Упрощает управление зависимостями в приложении, используя DSL на Kotlin.
    implementation(platform(libs.koin.bom)) // Управляет версиями библиотек Koin.
    implementation(libs.koin.core) // Ядро Koin.
    implementation(libs.koin.android) // Поддержка специфичных для Android компонентов (таких как ViewModel). [20]
    implementation(libs.koin.androidx.compose) // Интеграция Koin с Jetpack Compose.

    // Jetpack Compose: Современный UI-инструментарий для создания нативного интерфейса Android.
    implementation(platform(libs.androidx.compose.bom)) // BOM для управления версиями всех библиотек Compose, обеспечивая их совместимость. [3, 4, 5, 6]
    implementation(libs.androidx.ui) // Основные компоненты и лэйауты UI.
    implementation(libs.androidx.ui.graphics) // Низкоуровневые графические примитивы.
    implementation(libs.androidx.material3) // Реализация компонентов Material Design 3.
    implementation(libs.androidx.activity.compose) // Интеграция Compose с жизненным циклом Activity.
    implementation(libs.androidx.navigation.compose) // Навигация между Composable-экранами.
    implementation(libs.androidx.lifecycle.viewmodel.compose) // Интеграция ViewModel с Compose.
    implementation(libs.androidx.runtime.livedata) // Поддержка LiveData в Compose.
    implementation(libs.androidx.material.icons.extended.android)

    // AndroidX Core & Lifecycle: Основные компоненты и утилиты Android Jetpack.
    implementation(libs.androidx.core.ktx) // Kotlin-расширения для AndroidX Core.
    implementation(libs.androidx.lifecycle.runtime.ktx) // Поддержка корутин для жизненного цикла компонентов.

    // Инструменты для отладки и тестирования (Debug & Test).
    debugImplementation(libs.androidx.ui.tooling) // Инструменты для предпросмотра и отладки Compose UI.
    debugImplementation(libs.androidx.ui.test.manifest)
    implementation(libs.androidx.ui.tooling.preview) // Поддержка предпросмотра Composable-функций в Android Studio.
    testImplementation(libs.junit) // JUnit: фреймворк для юнит-тестирования.
    androidTestImplementation(libs.androidx.junit) // Расширения JUnit для Android-тестов.
    androidTestImplementation(libs.androidx.espresso.core) // Espresso: фреймворк для UI-тестирования.
    androidTestImplementation(platform(libs.androidx.compose.bom)) // BOM для тестовых библиотек Compose.
    androidTestImplementation(libs.androidx.ui.test.junit4) // Инструменты для тестирования Compose UI с использованием JUnit4.
}