plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.commit451.adapterlayout.sample"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.commit451.adapterlayout.sample"
        minSdk = 21
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
        vectorDrawables.useSupportLibrary = true
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro",
            )
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    lint {
        abortOnError = false
    }
}

dependencies {
    implementation(libs.appcompat)
    implementation(libs.material)

    implementation(libs.flowlayout) {
        exclude(group = "com.intellij", module = "annotations")
    }

    implementation(project(":adapterlayout"))
    implementation(project(":adapterflowlayout"))
}
