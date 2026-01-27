package ru.shift.android_intensive_sample.navigation.feature

import ru.shift.android_intensive_sample.feature.details.DetailsRoute
import ru.shift.android_intensive_sample.feature.history.presentation.HistoryRouter
import ru.shift.android_intensive_sample.navigation.GlobalRouter

class HistoryRouterImpl(private val globalRouter: GlobalRouter) : HistoryRouter {

	override fun openLoan(loanId: Long) {
		globalRouter.open(DetailsRoute(loanId))
	}
}