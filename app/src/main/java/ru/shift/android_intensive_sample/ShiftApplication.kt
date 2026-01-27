package ru.shift.android_intensive_sample

import android.app.Application
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin
import org.koin.core.logger.Level
import ru.shift.android_intensive_sample.di.network.networkModule
import ru.shift.android_intensive_sample.feature.details.di.detailsModule
import ru.shift.android_intensive_sample.feature.history.di.historyModule
import ru.shift.android_intensive_sample.main.di.mainModule
import ru.shift.android_intensive_sample.navigation.di.navigationModule

class ShiftApplication : Application() {

	override fun onCreate() {
		super.onCreate()

		startKoin {
			androidLogger(level = Level.DEBUG)
			androidContext(this@ShiftApplication)

			modules(
				navigationModule,
				networkModule,
				mainModule,
				historyModule,
				detailsModule,
			)
		}
	}
}