package ru.shift.android_intensive_sample.main

import android.annotation.SuppressLint
import androidx.compose.animation.AnimatedContentScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavController
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import ru.shift.andorid_intensive_sample.R
import ru.shift.android_intensive_sample.di.details.LoanDetailsProvider
import ru.shift.android_intensive_sample.di.details.LoanDetailsViewModelFactory
import ru.shift.android_intensive_sample.di.history.LoanHistoryProvider
import ru.shift.android_intensive_sample.di.history.LoanHistoryViewModelFactory
import ru.shift.android_intensive_sample.feature.details.DetailsRoute
import ru.shift.android_intensive_sample.feature.details.presentation.LoanDetailsViewModel
import ru.shift.android_intensive_sample.feature.details.ui.DetailsScreen
import ru.shift.android_intensive_sample.feature.history.HistoryRoute
import ru.shift.android_intensive_sample.history.presentation.LoanHistoryViewModel
import ru.shift.android_intensive_sample.history.ui.LoanHistoryScreen
import ru.shift.android_intensive_sample.feature.settings.SettingsRoute
import ru.shift.android_intensive_sample.feature.settings.ui.SettingsScreen

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun MainScreen() {
	val navController = rememberNavController()
	val selectedTab = rememberSaveable { mutableStateOf(NavigationOption.LOANS) }

	LaunchedEffect(key1 = Unit) {
		navController.addOnDestinationChangedListener { _, destination, _ ->
			val openedOption = NavigationOption.entries.firstOrNull { destination.hasRoute(it.route) }

			if (openedOption != null) {
				selectedTab.value = openedOption
			}
		}
	}

	Scaffold { paddingValues: PaddingValues ->
		Column(modifier = Modifier.padding(top = paddingValues.calculateTopPadding())) {
			NavHost(
				modifier = Modifier.weight(1f),
				navController = navController,
				startDestination = HistoryRoute,
			) {
				animatedComposable<HistoryRoute> {
					val loanHistoryViewModel: LoanHistoryViewModel = viewModel(
						factory = LoanHistoryViewModelFactory(
							LoanHistoryProvider.getLoanHistoryUseCase,
							LoanHistoryProvider.getFilteredLoansUseCase
						)
					)

					LoanHistoryScreen(
						loanHistoryViewModel = loanHistoryViewModel,
						onItemClick = { loanId ->
							navController.navigate(DetailsRoute(loanId))
						}
					)
				}
				animatedComposable<DetailsRoute> {
					val destination = it.toRoute<DetailsRoute>()
					val loanDetailsViewModel: LoanDetailsViewModel = viewModel(
						factory = LoanDetailsViewModelFactory(LoanDetailsProvider.getLoanUseCase, destination.loanId)
					)

					DetailsScreen(
						viewModel = loanDetailsViewModel,
						onBackClick = { navController.navigateUp() },
					)
				}
				animatedComposable<SettingsRoute> {
					SettingsScreen()
				}
			}
			BottomNavigation(
				navigationOptions = NavigationOption.entries,
				selectedNavigationOption = selectedTab.value,
				onItemClicked = { navOption ->
					when (navOption) {
						NavigationOption.LOANS    -> navController.openPoppingAllPrevious(HistoryRoute)
						NavigationOption.SETTINGS -> navController.openPoppingAllPrevious(SettingsRoute)
					}

					selectedTab.value = navOption
				}
			)
		}
	}
}

inline fun <reified T : Any> NavGraphBuilder.animatedComposable(noinline block: @Composable AnimatedContentScope.(NavBackStackEntry) -> Unit) {
	composable<T>(
		enterTransition = ENTER_TRANSITION,
		exitTransition = EXIT_TRANSITION,
		popEnterTransition = POP_ENTER_TRANSITION,
		popExitTransition = POP_EXIT_TRANSITION,
		content = block
	)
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
				onClick = { onItemClicked(option) },
				icon = { Icon(getIcon(option), "") },
				label = { Text(text = getLabel(option)) }
			)
		}
	}
}

private fun getIcon(option: NavigationOption): ImageVector =
	when (option) {
		NavigationOption.LOANS    -> Icons.Default.Home
		NavigationOption.SETTINGS -> Icons.Default.Settings
	}

@Composable
private fun getLabel(option: NavigationOption): String = stringResource(
	when (option) {
		NavigationOption.LOANS    -> R.string.bottom_bar_loans
		NavigationOption.SETTINGS -> R.string.bottom_bar_settings
	}
)

fun NavController.openPoppingAllPrevious(route: Any) {
	this.navigate(route) {
		popUpTo(graph.startDestinationId)
		launchSingleTop = true
	}
}