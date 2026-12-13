plugins { id("com.android.application"); id("org.jetbrains.kotlin.android") }
android {
    namespace = "com.murshid.soundimage"
    compileSdk = 34
    defaultConfig {
        applicationId = "com.murshid.soundimage"
        minSdk = 21
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }
    buildTypes { release { isMinifyEnabled = false } }
    compileOptions { sourceCompatibility = JavaVersion.VERSION_17; targetCompatibility = JavaVersion.VERSION_17 }
    kotlinOptions { jvmTarget = "17" }
}
dependencies { implementation("androidx.webkit:webkit:1.11.0") }
