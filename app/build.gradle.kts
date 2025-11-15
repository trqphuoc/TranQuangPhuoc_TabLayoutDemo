plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.tranquangphuoc_tablayoutdemo"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.tranquangphuoc_tablayoutdemo"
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

    //  BẠN CHỈ CẦN THÊM KHỐI NÀY VÀO:
    buildFeatures {
        viewBinding = true
    }
    //  KẾT THÚC PHẦN THÊM VÀO
}

dependencies {

    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
}