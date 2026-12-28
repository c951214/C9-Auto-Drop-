plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}
android {
    namespace = "com.c9.autodrop"
    compileSdk = 35
    defaultConfig {
        applicationId = "com.c9.autodrop"
        minSdk = 26
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }
}
