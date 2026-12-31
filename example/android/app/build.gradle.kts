plugins {
    id("com.android.application")
    // No Kotlin Gradle Plugin here: on AGP 9 built-in Kotlin compiles src/main/kotlin, and on
    // AGP 8 the Flutter Gradle Plugin applies the Kotlin Gradle Plugin itself (the `kotlin { }`
    // block below would not resolve otherwise). CI checks the APK contains MainActivity on both.
    // The Flutter Gradle Plugin must be applied after the Android Gradle Plugin.
    id("dev.flutter.flutter-gradle-plugin")
}

fun MutableSet<String>.keepAndroidAliases() {
    if ("he" in this) add("iw")
    if ("id" in this) add("in")
}

android {
    namespace = "me.didit.sdk.sdk_flutter_example"
    compileSdk = flutter.compileSdkVersion
    ndkVersion = flutter.ndkVersion

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    // Opt in with -PexampleLocales=en,he. Normal example builds keep every locale.
    val selected = providers.gradleProperty("exampleLocales").orNull
    androidResources {
        selected?.split(",")?.filter { it.isNotBlank() }?.let { localeFilters.addAll(it) }
        localeFilters.keepAndroidAliases()
    }

    defaultConfig {
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        selected?.let { testInstrumentationRunnerArguments["exampleLocales"] = it }
        // TODO: Specify your own unique Application ID (https://developer.android.com/studio/build/application-id.html).
        applicationId = "me.didit.sdk.sdk_flutter_example"
        // You can update the following values to match your application needs.
        // For more information, see: https://flutter.dev/to/review-gradle-config.
        minSdk = flutter.minSdkVersion
        targetSdk = flutter.targetSdkVersion
        versionCode = flutter.versionCode
        versionName = flutter.versionName
    }

    packaging {
        resources {
            pickFirsts += "META-INF/versions/9/OSGI-INF/MANIFEST.MF"
        }
    }

    buildTypes {
        release {
            // TODO: Add your own signing config for the release build.
            // Signing with the debug keys for now, so `flutter run --release` works.
            signingConfig = signingConfigs.getByName("debug")
        }
    }
}

kotlin {
    compilerOptions {
        jvmTarget = org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17
    }
}

flutter {
    source = "../.."
}

dependencies {
    // Flutter integration_test brings an older runner into the debug app.
    // AGP requires the test APK to use the same version as the app.
    val runner = "androidx.test:runner:1.6.2"
    debugImplementation(runner)
    androidTestImplementation(runner)
    implementation("androidx.appcompat:appcompat:1.6.1")
}

tasks.register("checkLocaleFilters") {
    doLast {
        fun verify(input: Set<String>, expected: Set<String> = input) {
            val filters = input.toMutableSet()
            repeat(2) { filters.keepAndroidAliases() }
            check(filters == expected) { "$input produced $filters instead of $expected" }
        }
        verify(emptySet())
        verify(setOf("en", "fr"))
        verify(setOf("iw", "in"))
        verify(setOf("he-rIL", "id-rID", "hi"))
        verify(setOf("en", "he"), setOf("en", "he", "iw"))
        verify(setOf("id"), setOf("id", "in"))
        verify(setOf("he", "iw", "id"), setOf("he", "iw", "id", "in"))
    }
}
