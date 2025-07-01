package ru.shift.android_intensive_sample

import android.app.Application
import org.koin.core.context.startKoin

class ShiftApplication : Application() {

	override fun onCreate() {
		super.onCreate()

		startKoin {
			modules(
			)
		}
	}
}