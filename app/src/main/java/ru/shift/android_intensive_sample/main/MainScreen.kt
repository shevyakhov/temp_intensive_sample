package ru.shift.android_intensive_sample

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import ru.shift.andorid_intensive_sample.R
import ru.shift.android_intensive_sample.di.details.LoanDetailsProvider
import ru.shift.android_intensive_sample.di.details.LoanDetailsViewModelFactory
import ru.shift.android_intensive_sample.di.history.LoanHistoryProvider
import ru.shift.android_intensive_sample.di.history.LoanHistoryViewModelFactory
import ru.shift.android_intensive_sample.feature.details.DetailsRoute
import ru.shift.android_intensive_sample.feature.details.presentation.LoanDetailsViewModel
import ru.shift.android_intensive_sample.feature.details.ui.DetailsScreen
import ru.shift.android_intensive_sample.feature.history.HistoryRoute
import ru.shift.android_intensive_sample.feature.history.presentation.LoanHistoryViewModel
import ru.shift.android_intensive_sample.feature.history.ui.LoanHistoryScreen
import ru.shift.android_intensive_sample.feature.settings.SettingsRoute
import ru.shift.android_intensive_sample.feature.settings.ui.SettingsScreen
import ru.shift.android_intensive_sample.main.ENTER_TRANSITION
import ru.shift.android_intensive_sample.main.EXIT_TRANSITION
import ru.shift.android_intensive_sample.main.NavigationOption
import ru.shift.android_intensive_sample.main.PREDICTIVE_EXIT_TRANSITION

@Composable
fun MainScreen() {
	val backStack = rememberNavBackStack(HistoryRoute)

	Scaffold { paddingValues: PaddingValues ->
		Column(modifier = Modifier.padding(top = paddingValues.calculateTopPadding())) {
			NavDisplay(
				modifier = Modifier.weight(1f),
				backStack = backStack,
				onBack = { backStack.removeLastOrNull() },
				transitionSpec = ENTER_TRANSITION,
				popTransitionSpec = EXIT_TRANSITION,
				predictivePopTransitionSpec = PREDICTIVE_EXIT_TRANSITION,
				entryProvider = entryProvider {
					entry<HistoryRoute> {
						val loanHistoryViewModel: LoanHistoryViewModel = viewModel(
							factory = LoanHistoryViewModelFactory(
								LoanHistoryProvider.getLoanHistoryUseCase,
								LoanHistoryProvider.getFilteredLoansUseCase,
							)
						)

						LoanHistoryScreen(
							loanHistoryViewModel,
							onItemClick = { loanId -> backStack.add(DetailsRoute(loanId)) }
						)
					}

					entry<DetailsRoute> { route ->
						val loanDetailsViewModel: LoanDetailsViewModel = viewModel(
							factory = LoanDetailsViewModelFactory(
								getLoanUseCase = LoanDetailsProvider.getLoanUseCase,
								loanId = route.loanId,
							)
						)

						DetailsScreen(
							viewModel = loanDetailsViewModel,
							onBackClick = { backStack.removeLastOrNull() },
						)
					}

					entry<SettingsRoute> {
						SettingsScreen()
					}
				}
			)

			BottomNavigation(
				navigationOptions = NavigationOption.entries,
				selectedNavigationOption = backStack.getNavigationOption(),
				onItemClicked = { navOption ->
					when (navOption) {
						NavigationOption.LOANS    -> {
							backStack.clearToRoot()
						}

						NavigationOption.SETTINGS -> {
							backStack.clearToRoot()
							backStack.add(SettingsRoute)
						}
					}
				}
			)
		}
	}
}

private fun NavBackStack<NavKey>.clearToRoot() {
	clear()
	add(HistoryRoute)
}

@Composable
private fun BottomNavigation(
	navigationOptions: List<NavigationOption>,
	selectedNavigationOption: NavigationOption,
	onItemClicked: (NavigationOption) -> Unit,
) {
	NavigationBar {
		for (option in navigationOptions) {
			NavigationBarItem(
				selected = selectedNavigationOption == option,
				icon = { Icon(painter = option.getIcon(), contentDescription = "") },
				label = { Text(text = option.getLabel()) },
				onClick = { onItemClicked(option) },
			)
		}
	}
}

private fun List<NavKey>.getNavigationOption(): NavigationOption =
	when (last()) {
		is SettingsRoute -> NavigationOption.SETTINGS
		else             -> NavigationOption.LOANS
	}

@Composable
private fun NavigationOption.getIcon(): Painter =
	when (this) {
		NavigationOption.LOANS    -> painterResource(R.drawable.ic_home)
		NavigationOption.SETTINGS -> painterResource(R.drawable.ic_settings)
	}

@Composable
private fun NavigationOption.getLabel(): String = stringResource(
	when (this) {
		NavigationOption.LOANS    -> R.string.bottom_bar_loans
		NavigationOption.SETTINGS -> R.string.bottom_bar_settings
	}
)