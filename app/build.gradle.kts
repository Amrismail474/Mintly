plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.compose.compiler)
    alias(libs.plugins.kotlin.serialization)
    id("com.google.devtools.ksp")
    id("com.google.dagger.hilt.android")
    id("com.google.firebase.crashlytics")
    id("com.google.gms.google-services")
    id("maven-publish")
}

android {
    namespace = "com.example.mintly"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.mintly"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        vectorDrawables {
            useSupportLibrary = true
        }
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
    ksp {
        arg("room.schemaLocation", "$projectDir/schemas")
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
    kotlinOptions {
        jvmTarget = "1.8"
    }
    buildFeatures {
        compose = true
    }
    composeOptions {
        kotlinCompilerExtensionVersion = "1.5.1"
    }
    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
}

dependencies {

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.graphics)
    implementation(libs.androidx.ui.tooling.preview)
    implementation(libs.androidx.material3)
    implementation(libs.firebase.firestore.ktx)
    implementation(libs.firebase.crashlytics.ktx)
    implementation(libs.androidx.paging.compose.android)
    implementation(libs.androidx.browser)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.ui.test.junit4)
    debugImplementation(libs.androidx.ui.tooling)
    debugImplementation(libs.androidx.ui.test.manifest)

    implementation(libs.androidx.foundation)
    implementation(libs.material3)
    implementation(libs.androidx.material)


    // Hilt dependencies
    implementation(libs.hilt.android)
    ksp(libs.hilt.compiler)
    //implementation ("androidx.hilt:hilt-lifecycle-viewmodel:1.0.0-alpha03")
    implementation(libs.androidx.lifecycle.viewmodel.compose)
    ksp(libs.symbol.processing.api.v19221017)
    implementation(libs.hilt.android)
    implementation(libs.androidx.hilt.navigation.compose)


    // Room dependencies
    implementation(libs.androidx.room.runtime)
    ksp(libs.androidx.room.compiler)
    implementation(libs.ksp.symbol.processing.api)
    implementation(libs.androidx.room.ktx)


    // Retrofit dependencies
    implementation(libs.retrofit)
    implementation(libs.converter.gson)
    implementation(libs.okhttp)
    implementation(libs.logging.interceptor.v450)
    implementation(libs.logging.interceptor)
    api(libs.androidx.datastore.preferences)
    api(libs.androidx.datastore)
    api(libs.androidx.datastore.preferences.core)

    implementation(libs.androidx.navigation.ui.ktx)


    //navigation
    implementation(libs.androidx.navigation.compose.v289)
    implementation(libs.androidx.lifecycle.runtime.compose)
    implementation(libs.androidx.navigation.compose.v289)
    implementation(libs.androidx.navigation.ui.ktx.v283)
    implementation(libs.accompanist.navigation.animation)


    implementation(libs.androidx.compose.navigation)

    implementation(libs.kotlinx.serialization.json)

    implementation(libs.androidx.activity.compose.v180alpha07)
    implementation(libs.accompanist.systemuicontroller)

    implementation(libs.androidx.credentials.core)
    implementation(libs.androidx.credentials.compat)

    implementation("com.googlecode.libphonenumber:libphonenumber:8.13.0")

    implementation("dev.chrisbanes.snapper:snapper:0.3.0")

    implementation("io.coil-kt:coil-compose:2.4.0")

    implementation("androidx.hilt:hilt-work:1.2.0")

    implementation("androidx.activity:activity-compose:1.9.2")
    implementation("androidx.work:work-runtime-ktx:2.10.1")
    implementation("com.squareup.retrofit2:converter-moshi:2.9.0")
    implementation("com.squareup.moshi:moshi-kotlin:1.15.0")
    implementation("androidx.core:core-splashscreen:1.0.1")

    implementation("androidx.compose.material3:material3:1.3.0")

    implementation("com.paystack.android:paystack-ui:0.0.9")


    implementation("com.google.firebase:firebase-firestore")


    implementation(platform("com.google.firebase:firebase-bom:34.4.0"))


    implementation("com.google.firebase:firebase-analytics")
    implementation("com.google.firebase:firebase-crashlytics")
    implementation("com.google.firebase:firebase-crashlytics-ktx")
    implementation("com.google.firebase:firebase-messaging")
    implementation("com.google.firebase:firebase-inappmessaging")
    implementation("com.google.firebase:firebase-inappmessaging-display")

    // Paging & Room
    implementation("androidx.paging:paging-runtime:3.2.1")
    implementation("androidx.room:room-paging:2.6.1")

    // Biometric
//    implementation("androidx.biometric:biometric-ktx:1.4.0-alpha02")
    implementation("androidx.biometric:biometric-ktx:1.3.0")

    // Material
    implementation("com.google.android.material:material:1.13.0")

    implementation("androidx.appcompat:appcompat:1.6.1")

    implementation("io.ktor:ktor-client-core:2.3.5")
    implementation("io.ktor:ktor-client-cio:2.3.5")
    implementation("io.ktor:ktor-client-websockets:2.3.5")
}