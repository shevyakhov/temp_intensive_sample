package ru.shift.android_intensive_sample

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import ru.shift.android_intensive_sample.details.DetailsRoute
import ru.shift.android_intensive_sample.details.DetailsScreen
import ru.shift.android_intensive_sample.history.HistoryRoute
import ru.shift.android_intensive_sample.history.LoanHistoryScreen
import ru.shift.android_intensive_sample.settings.SettingsRoute
import ru.shift.android_intensive_sample.settings.SettingsScreen

@Composable
fun MainScreen() {
	val navController = rememberNavController()

	Scaffold { paddingValues: PaddingValues ->
		NavHost(
			modifier = Modifier.padding(paddingValues),
			navController = navController,
			startDestination = HistoryRoute,
		) {
			composable<HistoryRoute> {
				LoanHistoryScreen(
					onItemClick = { loanId ->
						navController.navigate(DetailsRoute(loanId))
					}
				)
			}
			composable<DetailsRoute> {
				val destination = it.toRoute<DetailsRoute>()

				DetailsScreen(
					loanId = destination.loanId,
					onBackClick = {
						navController.navigateUp()
					}
				)
			}
			composable<SettingsRoute> {
				SettingsScreen()
			}
		}
	}
}