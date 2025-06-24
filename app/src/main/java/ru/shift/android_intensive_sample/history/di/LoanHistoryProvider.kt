package ru.shift.android_intensive_sample.history.di

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import ru.shift.android_intensive_sample.history.data.LoanHistoryApi
import ru.shift.android_intensive_sample.history.data.repository.LoanHistoryRepositoryImpl
import ru.shift.android_intensive_sample.history.domain.repository.LoanHistoryRepository
import ru.shift.android_intensive_sample.history.domain.usecase.GetFilteredLoansUseCase
import ru.shift.android_intensive_sample.history.domain.usecase.GetLoanHistoryUseCase
import ru.shift.android_intensive_sample.history.presentation.LoanHistoryItemConverter
import ru.shift.android_intensive_sample.history.presentation.LoanHistoryViewModel
import ru.shift.android_intensive_sample.network.NetworkModule.retrofit

object LoanHistoryProvider {

	private val loanHistoryApi: LoanHistoryApi = retrofit.create(LoanHistoryApi::class.java)
	val loanHistoryItemConverter: LoanHistoryItemConverter = LoanHistoryItemConverter()
	private val loanHistoryRepository: LoanHistoryRepository = LoanHistoryRepositoryImpl(loanHistoryApi)
	val getFilteredLoansUseCase = GetFilteredLoansUseCase()
	val getLoanHistoryUseCase: GetLoanHistoryUseCase = GetLoanHistoryUseCase(loanHistoryRepository)
}

@Suppress("UNCHECKED_CAST")
class LoanHistoryViewModelFactory(
	private val getLoanHistoryUseCase: GetLoanHistoryUseCase,
	private val getFilteredLoansUseCase: GetFilteredLoansUseCase,
	private val loanHistoryItemConverter: LoanHistoryItemConverter
) : ViewModelProvider.Factory {

	override fun <T : ViewModel> create(modelClass: Class<T>): T {
		if (modelClass.isAssignableFrom(LoanHistoryViewModel::class.java)) {
			return LoanHistoryViewModel(
				getLoanHistoryUseCase,
				getFilteredLoansUseCase,
				loanHistoryItemConverter,
			) as T
		}
		throw IllegalArgumentException("It can provide only login viewModel")
	}
}