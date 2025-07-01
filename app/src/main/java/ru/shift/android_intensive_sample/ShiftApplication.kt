package ru.shift.android_intensive_sample

import android.app.Application
import org.koin.core.context.startKoin
import ru.shift.android_intensive_sample.di.network.networkModule
import ru.shift.android_intensive_sample.feature.details.di.detailsModule
import ru.shift.android_intensive_sample.feature.history.di.historyModule

class ShiftApplication : Application() {

	override fun onCreate() {
		super.onCreate()

		startKoin {
			modules(
				networkModule,
				historyModule,
				detailsModule,
			)
		}
	}
}