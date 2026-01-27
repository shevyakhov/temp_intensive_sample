package ru.shift.android_intensive_sample.navigation.feature

import ru.shift.android_intensive_sample.feature.details.presentation.DetailsRouter
import ru.shift.android_intensive_sample.navigation.GlobalRouter

class DetailsRouterImpl(private val globalRouter: GlobalRouter) : DetailsRouter {

	override fun goBack() {
		globalRouter.pop()
	}
}