
plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.apex.desktop"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.apex.desktop"
        minSdk = 23
        targetSdk = 35
        versionCode = 1
        versionName = "2.0"
    }
}
