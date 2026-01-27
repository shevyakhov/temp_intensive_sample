package ru.shift.android_intensive_sample.history.presentation

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import ru.shift.android_intensive_sample.feature.history.presentation.HistoryRouter
import ru.shift.android_intensive_sample.history.domain.entity.LoanHistoryItem
import ru.shift.android_intensive_sample.history.domain.usecase.GetFilteredLoansUseCase
import ru.shift.android_intensive_sample.history.domain.usecase.GetLoanHistoryUseCase

class LoanHistoryViewModel(
	private val getLoanHistoryUseCase: GetLoanHistoryUseCase,
	private val getFilteredLoansUseCase: GetFilteredLoansUseCase,
	private val router: HistoryRouter,
) : ViewModel() {

	private val _state = MutableLiveData<LoanHistoryState>(LoanHistoryState.Initial)
	val state: LiveData<LoanHistoryState> = _state

	fun loadData() {
		if (_state.value is LoanHistoryState.Loading || _state.value is LoanHistoryState.Content) {
			return
		}

		_state.value = LoanHistoryState.Loading

		viewModelScope.launch {
			try {
				val loanHistoryItems = getLoanHistoryUseCase.invoke()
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

	fun openLoan(loanId: Long) {
		router.openLoan(loanId)
	}
}