import java.util.Properties
import java.io.FileInputStream

plugins {
    id("com.android.application")
    id("com.google.gms.google-services")
    id("kotlin-android")
    id("dev.flutter.flutter-gradle-plugin")
}

android {
    namespace = "com.lyra.musicplayer"
    ndkVersion = "28.2.13676358"
    compileSdk = 37

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
        isCoreLibraryDesugaringEnabled = true
    }

    kotlinOptions {
        jvmTarget = "17"
    }

    defaultConfig {
        applicationId = "com.lyra.musicplayer"
        minSdk = flutter.minSdkVersion
        targetSdk = flutter.targetSdkVersion
        versionCode = flutter.versionCode
        versionName = flutter.versionName
    }

    val keystorePropertiesFile = rootProject.file("key.properties")
    val keystoreProperties = Properties()
    if (keystorePropertiesFile.exists()) {
        keystoreProperties.load(FileInputStream(keystorePropertiesFile))
    }

    signingConfigs {
        create("release") {
            if (!keystorePropertiesFile.exists()) {
                throw GradleException(
                    "Release signing credentials missing: create android/key.properties with storePassword, keyPassword, keyAlias, and storeFile."
                )
            }
            keyAlias = keystoreProperties.getProperty("keyAlias")
            keyPassword = keystoreProperties.getProperty("keyPassword")
            storeFile = file(keystoreProperties.getProperty("storeFile"))
            storePassword = keystoreProperties.getProperty("storePassword")
        }
    }

    buildTypes {
        release {
            signingConfig = signingConfigs.getByName("release")
        }
    }
}

dependencies {
    coreLibraryDesugaring("com.android.tools:desugar_jdk_libs:2.1.4")
}

flutter {
    source = "../.."
}

// ساخت کپی APK با نام Lyra.apk
tasks.register("renameReleaseApk") {
    dependsOn("assembleRelease")

    doLast {
        val outputDir = layout.buildDirectory
            .dir("outputs/flutter-apk")
            .get()
            .asFile

        val sourceFile = outputDir.resolve("app-release.apk")
        val targetFile = outputDir.resolve("Lyra.apk")

        if (sourceFile.exists()) {
            sourceFile.copyTo(targetFile, overwrite = true)
            println("APK created: ${targetFile.absolutePath}")
        } else {
            error("Release APK not found: ${sourceFile.absolutePath}")
        }
    }
}

// ساخت کپی AAB با نام Lyra.aab
tasks.register("renameReleaseAab") {
    dependsOn("bundleRelease")

    doLast {
        val outputDir = layout.buildDirectory
            .dir("outputs/bundle/release")
            .get()
            .asFile

        val sourceFile = outputDir.resolve("app-release.aab")
        val targetFile = outputDir.resolve("Lyra.aab")

        if (sourceFile.exists()) {
            sourceFile.copyTo(targetFile, overwrite = true)
            println("AAB created: ${targetFile.absolutePath}")
        } else {
            error("Release AAB not found: ${sourceFile.absolutePath}")
        }
    }
}