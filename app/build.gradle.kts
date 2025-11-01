plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.newandromo.dev345857.app699865"
    compileSdk {
        version = release(36)
    }

    defaultConfig {
        applicationId = "com.newandromo.dev345857.app699865"
        minSdk = 24
        targetSdk = 36
        versionCode = 1011
        versionName = "10.11.1"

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
    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
}