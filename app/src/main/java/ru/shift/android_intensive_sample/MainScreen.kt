package ru.shift.android_intensive_sample

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import ru.shift.android_intensive_sample.details.DetailsRoute
import ru.shift.android_intensive_sample.details.DetailsScreen
import ru.shift.android_intensive_sample.history.HistoryRoute
import ru.shift.android_intensive_sample.history.LoanHistoryScreen
import ru.shift.android_intensive_sample.settings.SettingsRoute
import ru.shift.android_intensive_sample.settings.SettingsScreen

@Composable
fun MainScreen() {
	val backStack = rememberNavBackStack(HistoryRoute)

	Scaffold { paddingValues: PaddingValues ->
		NavDisplay(
			modifier = Modifier.padding(paddingValues),
			backStack = backStack,
			onBack = { backStack.removeLastOrNull() },
			entryProvider = entryProvider {
				entry<HistoryRoute> {
					LoanHistoryScreen(
						onItemClick = { loanId -> backStack.add(DetailsRoute(loanId)) }
					)
				}

				entry<DetailsRoute> { route ->
					DetailsScreen(
						loanId = route.loanId,
						onBackClick = { backStack.removeLastOrNull() }
					)
				}

				entry<SettingsRoute> {
					SettingsScreen()
				}
			}
		)
	}
}