plugins {
    id("com.android.application")
}

android {
    namespace = "com.nurseflow.focus"
    compileSdk = 37

    defaultConfig {
        applicationId = "com.nurseflow.focus"
        minSdk = 23
        targetSdk = 37
        versionCode = 50
        versionName = "5.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}
