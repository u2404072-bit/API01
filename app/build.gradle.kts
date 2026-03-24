plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
}

android {
    namespace = "com.example.api01"
    compileSdk {
        version = release(36)
    }

    defaultConfig {
        applicationId = "com.example.api01"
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
    kotlinOptions {
        jvmTarget = "11"
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.androidx.recyclerview)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)

//         // add retrofit dependency
//    implementation("com.squareup.retrofit2:retrofit:3.1.0-SNAPSHOT")
//         // gson
//    implementation("com.squareup.retrofit2:converter-gson:2.13.2")             // version ar jonno error aste pare
//         //

    // add retrofit dependency
    implementation("com.squareup.retrofit2:retrofit:3.0.0")
// gson
    implementation("com.squareup.retrofit2:converter-gson:3.0.0")
// picasso for loading images in my Image View
    implementation("com.squareup.picasso:picasso:2.71828")
}