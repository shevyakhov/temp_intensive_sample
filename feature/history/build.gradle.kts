plugins {
	alias(libs.plugins.android.library)
	alias(libs.plugins.kotlin.android)
	alias(libs.plugins.kotlin.compose)
	alias(libs.plugins.jetbrains.kotlin.serialization)
}

android {
	namespace = "ru.shift.andorid_intensive_sample.feature.history"
	compileSdk = 35

	defaultConfig {
		minSdk = 26

		testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
		consumerProguardFiles("consumer-rules.pro")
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
	implementation(libs.androidx.runtime.livedata)

	// Превью для Compose
	debugImplementation(libs.androidx.ui.tooling)
	implementation(libs.androidx.ui.tooling.preview)

	// Сеть
	implementation(libs.retrofit.core)
	implementation(libs.kotlinx.serialization.json)

	// Асинхронное программирование
	implementation(libs.kotlinx.coroutines.android)

	// Dependency Injection
	implementation(platform(libs.koin.bom))
	implementation(libs.koin.core)
	implementation(libs.koin.compose)
}