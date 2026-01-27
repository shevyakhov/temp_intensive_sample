package ru.shift.android_intensive_sample.feature.details.presentation

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import ru.shift.android_intensive_sample.feature.details.domain.GetLoanUseCase

class LoanDetailsViewModel(
	private val getLoanUseCase: GetLoanUseCase,
	private val router: DetailsRouter,
	private val loanId: Long,
) : ViewModel() {

	private val _state = MutableLiveData<DetailsScreenState>(DetailsScreenState.Initial)
	val state: LiveData<DetailsScreenState> = _state

	fun loadLoanDetails() {
		if (_state.value is DetailsScreenState.Loading || state.value is DetailsScreenState.Content) {
			return
		}

		_state.value = DetailsScreenState.Loading

		viewModelScope.launch {
			try {
				val loan = getLoanUseCase.invoke(loanId)
				_state.value = DetailsScreenState.Content(loan = loan)
			} catch (e: Exception) {
				_state.value = DetailsScreenState.Error(message = e.message.orEmpty())
			}
		}
	}

	fun goBack() {
		router.goBack()
	}
}