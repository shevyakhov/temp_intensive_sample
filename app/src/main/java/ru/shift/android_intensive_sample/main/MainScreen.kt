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
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavController
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import org.koin.androidx.compose.koinViewModel
import org.koin.compose.koinInject
import org.koin.core.parameter.parametersOf
import ru.shift.andorid_intensive_sample.R
import ru.shift.android_intensive_sample.feature.details.DetailsRoute
import ru.shift.android_intensive_sample.feature.details.ui.DetailsScreen
import ru.shift.android_intensive_sample.feature.history.HistoryRoute
import ru.shift.android_intensive_sample.feature.settings.SettingsRoute
import ru.shift.android_intensive_sample.feature.settings.ui.SettingsScreen
import ru.shift.android_intensive_sample.history.ui.LoanHistoryScreen
import ru.shift.android_intensive_sample.main.presentation.MainViewModel
import ru.shift.android_intensive_sample.main.presentation.NavigationOption
import ru.shift.android_intensive_sample.navigation.NavControllerHolder

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun MainScreen() {
	val navController = rememberNavController()
	val globalRouterImpl = koinInject<NavControllerHolder>()

	val mainViewModel = koinViewModel<MainViewModel>()

	val state by mainViewModel.state.collectAsStateWithLifecycle()

	DisposableEffect(key1 = Unit) {
		navController.addOnDestinationChangedListener { _, destination, _ ->
			val openedOption = state.navigationOptions.firstOrNull { destination.hasRoute(it.route) }
			mainViewModel.handleOpenedScreen(openedOption)
		}

		globalRouterImpl.setNavController(navController)
		onDispose {
			globalRouterImpl.clearNavController()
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
					LoanHistoryScreen(loanHistoryViewModel = koinViewModel())
				}
				animatedComposable<DetailsRoute> {
					val destination = it.toRoute<DetailsRoute>()

					DetailsScreen(
						viewModel = koinViewModel { parametersOf(destination.loanId) }
					)
				}
				animatedComposable<SettingsRoute> {
					SettingsScreen()
				}
			}
			BottomNavigation(
				navigationOptions = state.navigationOptions,
				selectedNavigationOption = state.selectedNavOption,
				onItemClicked = mainViewModel::openOption,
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
	selectedNavigationOption: NavigationOption?,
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