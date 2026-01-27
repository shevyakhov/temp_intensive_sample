package ru.shift.android_intensive_sample.main.presentation

import ru.shift.android_intensive_sample.feature.history.HistoryRoute
import ru.shift.android_intensive_sample.feature.settings.SettingsRoute
import kotlin.reflect.KClass

enum class NavigationOption(val route: KClass<*>) {
	LOANS(HistoryRoute::class),
	SETTINGS(SettingsRoute::class),
}