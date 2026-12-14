plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}
android {
    namespace = "com.tgmapperlite"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.tgmapperlite"
        minSdk = 23
        targetSdk = 28
        versionCode = 1
        versionName = "1.0"
    }
}
