import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
	alias(libs.plugins.android.library)
	alias(libs.plugins.kotlin.compose)
	alias(libs.plugins.jetbrains.kotlin.serialization)
}

android {
	namespace = "ru.shift.andorid_intensive_sample.feature.details"
	compileSdk = 37

	defaultConfig {
		minSdk = 30
	}

	compileOptions {
		sourceCompatibility = JavaVersion.VERSION_11
		targetCompatibility = JavaVersion.VERSION_11
	}
}

kotlin {
	compilerOptions {
		jvmTarget = JvmTarget.JVM_11
	}
}

dependencies {
	implementation(project(":shared:loan"))
	implementation(project(":util:date"))
	implementation(project(":component:progress"))

	implementation(libs.androidx.core.ktx)
	implementation(libs.androidx.lifecycle.runtime.ktx)

	// Compose
	implementation(libs.androidx.activity.compose)
	implementation(platform(libs.androidx.compose.bom))
	implementation(libs.androidx.ui)
	implementation(libs.androidx.ui.graphics)
	implementation(libs.androidx.material3)
	implementation(libs.androidx.lifecycle.runtime.ktx)
	implementation(libs.androidx.lifecycle.viewmodel.navigation3)

	// Превью для Compose
	debugImplementation(libs.androidx.ui.tooling)
	implementation(libs.androidx.ui.tooling.preview)

	// Сеть
	implementation(libs.retrofit.core)
	implementation(libs.kotlinx.serialization.json)

	// Асинхронное программирование
	implementation(libs.kotlinx.coroutines.android)
}