package ru.shift.android_intensive_sample.feature.history.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import ru.shift.android_intensive_sample.feature.history.domain.entity.LoanHistoryItem
import ru.shift.android_intensive_sample.feature.history.domain.usecase.GetFilteredLoansUseCase
import ru.shift.android_intensive_sample.feature.history.domain.usecase.GetLoanHistoryUseCase

class LoanHistoryViewModel(
	private val getLoanHistoryUseCase: GetLoanHistoryUseCase,
	private val getFilteredLoansUseCase: GetFilteredLoansUseCase,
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
				val loanHistoryItems = getLoanHistoryUseCase()
				_state.value = LoanHistoryState.Content(
					loans = loanHistoryItems,
					searchState = getSearchState(query = "", loanHistoryItems)
				)
			} catch (e: Exception) {
				_state.value = LoanHistoryState.Error(message = e.message.orEmpty())
			}
		}
	}

	fun searchLoans(query: String) {
		val currentState = _state.value as? LoanHistoryState.Content ?: return
		_state.value = currentState.copy(searchState = getSearchState(query, currentState.loans))
	}

	private fun getSearchState(query: String, loans: List<LoanHistoryItem>): SearchState {
		val filteredLoans = getFilteredLoansUseCase(query, loans)

		return if (filteredLoans.isEmpty()) {
			SearchState.NotFound(query)
		} else {
			SearchState.Found(
				query = query,
				loans = filteredLoans,
			)
		}
	}
}