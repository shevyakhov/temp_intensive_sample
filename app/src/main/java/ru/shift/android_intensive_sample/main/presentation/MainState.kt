package ru.shift.android_intensive_sample.main.presentation

data class MainState(
	val navigationOptions: List<NavigationOption>,
	val selectedNavOption: NavigationOption?,
)