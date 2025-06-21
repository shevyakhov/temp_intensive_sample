package ru.shift.android_intensive_sample.history.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import ru.shift.android_intensive_sample.data.LoanHistoryItem
import ru.shift.android_intensive_sample.history.domain.usecase.GetLoanHistoryUseCase
import ru.shift.android_intensive_sample.history.domain.usecase.findLoans

class LoanHistoryViewModel(
	private val getLoanHistoryUseCase: GetLoanHistoryUseCase,
	private val loanHistoryItemConverter: LoanHistoryItemConverter
) : ViewModel() {

	private val _state = MutableStateFlow<LoanHistoryState>(LoanHistoryState.Initial)
	val state: StateFlow<LoanHistoryState> = _state

	fun loadData() {
		if (_state.value is LoanHistoryState.Loading || _state.value is LoanHistoryState.Content) {
			return
		}

		_state.value = LoanHistoryState.Loading

		viewModelScope.launch {
			try {
				val loanHistoryItems = getLoanHistoryItems()
				_state.value = LoanHistoryState.Content(
					loans = loanHistoryItems,
					searchState = findLoans(query = "", loanHistoryItems)
				)
			} catch (e: Exception) {
				_state.value = LoanHistoryState.Error(message = e.message.orEmpty())
			}
		}
	}

	fun searchLoans(query: String) {
		val currentState = _state.value as? LoanHistoryState.Content ?: return
		_state.value = currentState.copy(searchState = findLoans(query, currentState.loans))
	}

	private suspend fun getLoanHistoryItems(): List<LoanHistoryItem> {
		val loanHistoryItemModels = getLoanHistoryUseCase.invoke()
		return loanHistoryItemModels.map(loanHistoryItemConverter::convert)
	}
}