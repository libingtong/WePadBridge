plugins {
    autowire(libs.plugins.android.application)
    autowire(libs.plugins.kotlin.android)
    autowire(libs.plugins.kotlin.ksp)
}

android {
    namespace = property.project.app.packageName
    compileSdk = property.project.android.compileSdk

    defaultConfig {
        applicationId = property.project.app.packageName
        minSdk = property.project.android.minSdk
        targetSdk = property.project.android.targetSdk
        versionName = property.project.app.versionName
        versionCode = property.project.app.versionCode
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }
    signingConfigs {
        create("release") {
            // Use debug keystore for release builds
            storeFile = file("${System.getProperty("user.home")}/.android/debug.keystore")
            storePassword = "android"
            keyAlias = "androiddebugkey"
            keyPassword = "android"
        }
    }
    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
            signingConfig = signingConfigs.getByName("release")
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
        freeCompilerArgs = listOf(
            "-Xno-param-assertions",
            "-Xno-call-assertions",
            "-Xno-receiver-assertions"
        )
    }
    buildFeatures {
        buildConfig = true
        viewBinding = true
    }
    lint { checkReleaseBuilds = false }

    // TODO Please visit https://highcapable.github.io/YukiHookAPI/en/api/special-features/host-inject
    // TODO 请参考 https://highcapable.github.io/YukiHookAPI/zh-cn/api/special-features/host-inject
    // androidResources.additionalParameters += listOf("--allow-reserved-package-id", "--package-id", "0x64")
}

dependencies {
    compileOnly("de.robv.android.xposed:api:82")
    ksp("com.highcapable.yukihookapi:ksp-xposed:1.3.0")
    implementation("com.highcapable.yukihookapi:api:1.3.0")

    // Optional: KavaRef (https://github.com/HighCapable/KavaRef)
    implementation("com.highcapable.kavaref:kavaref-core:1.0.1")
    implementation("com.highcapable.kavaref:kavaref-extension:1.0.1")

    // Optional: Hikage (https://github.com/BetterAndroid/Hikage)
    ksp("com.highcapable.hikage:hikage-compiler:1.0.0")
    implementation("com.highcapable.hikage:hikage-core:1.0.1")
    implementation("com.highcapable.hikage:hikage-extension:1.0.0")
    implementation("com.highcapable.hikage:hikage-widget-androidx:1.0.0")
    implementation("com.highcapable.hikage:hikage-widget-material:1.0.0")

    // Optional: BetterAndroid (https://github.com/BetterAndroid/BetterAndroid)
    implementation("com.highcapable.betterandroid:ui-component:1.0.8")
    implementation("com.highcapable.betterandroid:ui-extension:1.0.7")
    implementation("com.highcapable.betterandroid:system-extension:1.0.3")

    implementation("com.github.duanhong169:drawabletoolbox:1.0.7")

    implementation("androidx.core:core-ktx:1.16.0")
    implementation("androidx.appcompat:appcompat:1.7.1")
    implementation("androidx.constraintlayout:constraintlayout:2.2.1")

    implementation("com.google.android.material:material:1.12.0")

    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.3.0")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.7.0")
}