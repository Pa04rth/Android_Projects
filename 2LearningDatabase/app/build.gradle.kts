plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.database"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "com.example.database"
        minSdk = 24
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            optimization {
                enable = true
                packageScope = setOf("androidx.**", "kotlin.**", "kotlinx.**")
            }
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    implementation(libs.androidx.activity.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.androidx.core.ktx)
    implementation(libs.material)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
    // Retrofit: HTTP communication
    implementation("com.squareup.retrofit2:retrofit:2.11.0")
// Convert JSON responses into Kotlin objects
    implementation("com.squareup.retrofit2:converter-gson:2.11.0")
// Coroutines: asynchronous network requests
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.9.0")
// Lifecycle-aware coroutine support
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.7")
}