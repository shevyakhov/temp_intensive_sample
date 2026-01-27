package ru.shift.android_intensive_sample.main.presentation

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class MainViewModel(
	private val router: MainRouter,
) : ViewModel() {

	private val _state = MutableStateFlow(
		MainState(
			NavigationOption.entries,
			NavigationOption.LOANS,
		)
	)
	val state: StateFlow<MainState> = _state

	fun openOption(option: NavigationOption) {
		if (state.value.selectedNavOption == option) {
			return
		}

		_state.value = _state.value.copy(selectedNavOption = option)

		when (option) {
			NavigationOption.LOANS    -> router.openLoans()
			NavigationOption.SETTINGS -> router.openSettings()
		}
	}

	fun handleOpenedScreen(option: NavigationOption?) {
		_state.value = _state.value.copy(selectedNavOption = option)
	}
}