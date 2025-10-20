plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    // id("kotlin-kapt") // Tạm thời comment
    // id("dagger.hilt.android.plugin") // Tạm thời comment
    // id("com.google.gms.google-services") // Tạm thời comment
}

android {
    namespace = "com.evservicecenter.mobile"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.evservicecenter.mobile"
        minSdk = 24
        targetSdk = 34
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
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
    
    kotlinOptions {
        jvmTarget = "1.8"
    }
    
    buildFeatures {
        // compose = true // Tạm thời comment
        viewBinding = true
        dataBinding = false // Tắt hoàn toàn để tránh lỗi
    }
    
    // composeOptions {
    //     kotlinCompilerExtensionVersion = "1.5.4"
    // }
}

dependencies {
    // Core Android
    implementation("androidx.core:core-ktx:1.12.0")
    implementation("androidx.appcompat:appcompat:1.6.1")
    implementation("com.google.android.material:material:1.11.0")
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")
    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.7.0")
    implementation("androidx.lifecycle:lifecycle-livedata-ktx:2.7.0")
    implementation("androidx.navigation:navigation-fragment-ktx:2.7.6")
    implementation("androidx.navigation:navigation-ui-ktx:2.7.6")
    
    // Network - Retrofit & OkHttp
    implementation("com.squareup.retrofit2:retrofit:2.9.0")
    implementation("com.squareup.retrofit2:converter-gson:2.9.0")
    implementation("com.squareup.okhttp3:okhttp:4.12.0")
    implementation("com.squareup.okhttp3:logging-interceptor:4.12.0")
    
    // JSON
    implementation("com.google.code.gson:gson:2.10.1")
    
    // Jetpack Compose BOM - Tạm thời comment
    // implementation(platform("androidx.compose:compose-bom:2023.10.01"))
    // implementation("androidx.compose.ui:ui")
    // implementation("androidx.compose.ui:ui-graphics")
    // implementation("androidx.compose.ui:ui-tooling-preview")
    // implementation("androidx.compose.material3:material3")
    // implementation("androidx.activity:activity-compose:1.8.1")
    
    // Compose Navigation - Tạm thời comment
    // implementation("androidx.navigation:navigation-compose:2.7.6")
    
    // Compose ViewModel - Tạm thời comment
    // implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.7.0")
    
    // Dependency Injection - Hilt (tạm thời comment)
    // implementation("com.google.dagger:hilt-android:2.48")
    // kapt("com.google.dagger:hilt-compiler:2.48")
    // implementation("androidx.hilt:hilt-navigation-compose:1.1.0")
    
    // Networking
    implementation("com.squareup.retrofit2:retrofit:2.9.0")
    implementation("com.squareup.retrofit2:converter-gson:2.9.0")
    implementation("com.squareup.okhttp3:okhttp:4.12.0")
    implementation("com.squareup.okhttp3:logging-interceptor:4.12.0")
    
    // Image Loading
    implementation("com.github.bumptech.glide:glide:4.16.0")
    
    // RecyclerView
    implementation("androidx.recyclerview:recyclerview:1.3.2")
    // kapt("com.github.bumptech.glide:compiler:4.16.0") // Tạm thời comment
    
    // Google Services (tạm thời comment để tránh lỗi)
    // implementation("com.google.android.gms:play-services-auth:20.7.0")
    // implementation("com.google.firebase:firebase-bom:32.7.0")
    // implementation("com.google.firebase:firebase-auth-ktx")
    
    // Validation
    implementation("com.mobsandgeeks:android-saripaar:2.0.3")
    
    // Testing
    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.1.5")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.5.1")
    
    // Compose Testing - Tạm thời comment
    // androidTestImplementation("androidx.compose.ui:ui-test-junit4")
    // debugImplementation("androidx.compose.ui:ui-tooling")
    // debugImplementation("androidx.compose.ui:ui-test-manifest")
}