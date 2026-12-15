/*
 * Copyright © 2019 Abigail Getman-Pickering. All rights reserved.
 */

// we should probably update this library


// don't lint their code
tasks.whenTaskAdded {
    if (this.name.startsWith("lint")) {
        this.enabled = false
    }
}

plugins {
    id("com.android.library")
}

android {
    // Note that these versions must be kept in sync with the versions in the main build.gradle
    compileSdk = 37
    compileSdkMinor = 1

    defaultConfig {
        minSdk = 24
        //targetSdk = 35
    }

    buildTypes {
        release {
            isMinifyEnabled = false // should this be true?
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.txt")
        }
    }
    buildFeatures {
        aidl = true
        buildConfig = true
    }
    namespace = "org.opencv"
}
