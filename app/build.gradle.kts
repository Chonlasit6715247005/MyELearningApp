plugins {
    id("com.android.application")
}

android {
    namespace = "com.example.myelearningapp"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.example.myelearningapp"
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
}

dependencies {
    // Dependencies หลักของ Android UI
    implementation("androidx.appcompat:appcompat:1.6.1")
    implementation("com.google.android.material:material:1.11.0")
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")

    // Dependencies สำหรับการ Test
    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.1.5")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.5.1")
}

// --- บล็อกสำคัญที่สุดสำหรับแก้ปัญหา com.google.common.base.VerifyException ---
// บล็อกนี้จะบังคับให้ Library ทั้งหมดในโปรเจค (ทั้งทางตรงและทางอ้อม)
// ต้องใช้ Guava Library เวอร์ชัน 31.0.1-android ที่เสถียร เพียงเวอร์ชันเดียว
configurations.all {
    resolutionStrategy {
        force("com.google.guava:guava:31.0.1-android")
    }
}