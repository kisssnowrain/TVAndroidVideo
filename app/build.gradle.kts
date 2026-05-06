plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.myapplication"
    compileSdk {
        version = release(36) {
            minorApiLevel = 1
        }
    }

    defaultConfig {
        applicationId = "com.example.myapplication"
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
}

dependencies {
    implementation(files("libs/AudioApi.jar"))
    implementation(files("libs/glide-3.7.0.jar"))
    implementation(files("libs/Java-WebSocket-1.3.0.jar"))
    implementation(files("libs/okhttp-3.2.0.jar"))
    implementation(files("libs/okio-1.6.0.jar"))
    implementation(files("libs/universal-image-loader-1.9.5.jar"))
    implementation(libs.androidx.annotation.jvm)
    implementation(libs.androidx.core)
}