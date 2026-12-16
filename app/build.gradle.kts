plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.abvq"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "com.example.abvq"
        minSdk = 24
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            optimization {
                enable = true
                packageScope = setOf("androidx.**", "kotlin.**", "kotlinx.**")
            }
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    implementation(libs.androidx.activity.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.androidx.core.ktx)
    implementation(libs.material)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)


    implementation("androidx.appcompat:appcompat:1.8.0")

    implementation("com.google.android.material:material:1.14.0")

    implementation("androidx.drawerlayout:drawerlayout:1.2.0")

    implementation("androidx.navigation:navigation-fragment:2.10.2")

    implementation("androidx.navigation:navigation-ui:2.10.2")

    implementation("de.hdodenhof:circleimageview:3.1.0")
}