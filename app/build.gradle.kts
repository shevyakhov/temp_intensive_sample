import com.android.build.api.dsl.ApplicationExtension
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.jetbrains.kotlin.serialization)
}

configure<ApplicationExtension> {
    namespace = "ru.shift.andorid_intensive_sample"
    compileSdk = 37

    defaultConfig {
        applicationId = "ru.shift.andorid_intensive_sample"
        minSdk = 30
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
    buildFeatures {
        compose = true
    }
}

kotlin {
	compilerOptions {
		jvmTarget = JvmTarget.JVM_11
	}
}

dependencies {
	implementation(project(":component:progress"))
	implementation(project(":component:theme"))
	implementation(project(":shared:loan"))
	implementation(project(":util:date"))
	implementation(project(":feature:details"))
	implementation(project(":feature:history"))
	implementation(project(":feature:settings"))

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.lifecycle.viewmodel.navigation3)

    // Compose
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.graphics)
    implementation(libs.androidx.material3)

	// Превью для Compose
    debugImplementation(libs.androidx.ui.tooling)
    implementation(libs.androidx.ui.tooling.preview)

    // Навигация с Compose
    implementation(libs.androidx.navigation3.runtime)
    implementation(libs.androidx.navigation3.ui)

	// Работа с сетью
	implementation(libs.retrofit.core)
	implementation(libs.retrofit.converter.kotlinxserialization)
	implementation(libs.okhttp.logginginterceptor)

    // Сериализация JSON
    implementation(libs.kotlinx.serialization.json)

	// Асинхронное программирование
	implementation(libs.kotlinx.coroutines.android)
}