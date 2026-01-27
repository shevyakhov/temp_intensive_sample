package ru.shift.android_intensive_sample.navigation.feature

import ru.shift.android_intensive_sample.feature.history.HistoryRoute
import ru.shift.android_intensive_sample.feature.settings.SettingsRoute
import ru.shift.android_intensive_sample.main.presentation.MainRouter
import ru.shift.android_intensive_sample.navigation.GlobalRouter

class MainRouterImpl(private val globalRouter: GlobalRouter) : MainRouter {

	override fun openLoans() {
		globalRouter.openPoppingAllPrevious(HistoryRoute)
	}

	override fun openSettings() {
		globalRouter.openPoppingAllPrevious(SettingsRoute)
	}
}