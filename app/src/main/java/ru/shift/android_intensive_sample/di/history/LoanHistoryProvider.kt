package ru.shift.android_intensive_sample.di.history

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import ru.shift.android_intensive_sample.di.network.NetworkModule.retrofit
import ru.shift.android_intensive_sample.feature.history.data.LoanHistoryApi
import ru.shift.android_intensive_sample.feature.history.data.converter.LoanHistoryItemConverter
import ru.shift.android_intensive_sample.feature.history.data.repository.LoanHistoryRepositoryImpl
import ru.shift.android_intensive_sample.feature.history.domain.repository.LoanHistoryRepository
import ru.shift.android_intensive_sample.feature.history.domain.usecase.GetFilteredLoansUseCase
import ru.shift.android_intensive_sample.feature.history.domain.usecase.GetLoanHistoryUseCase
import ru.shift.android_intensive_sample.feature.history.presentation.LoanHistoryViewModel

object LoanHistoryProvider {

	private val loanHistoryApi: LoanHistoryApi = retrofit.create(LoanHistoryApi::class.java)
	private val loanHistoryItemConverter: LoanHistoryItemConverter = LoanHistoryItemConverter()
	private val loanHistoryRepository: LoanHistoryRepository = LoanHistoryRepositoryImpl(loanHistoryApi, loanHistoryItemConverter)
	val getFilteredLoansUseCase = GetFilteredLoansUseCase()
	val getLoanHistoryUseCase: GetLoanHistoryUseCase = GetLoanHistoryUseCase(loanHistoryRepository)
}

@Suppress("UNCHECKED_CAST")
class LoanHistoryViewModelFactory(
	private val getLoanHistoryUseCase: GetLoanHistoryUseCase,
	private val getFilteredLoansUseCase: GetFilteredLoansUseCase,
) : ViewModelProvider.Factory {

	override fun <T : ViewModel> create(modelClass: Class<T>): T {
		if (modelClass.isAssignableFrom(LoanHistoryViewModel::class.java)) {
			return LoanHistoryViewModel(
				getLoanHistoryUseCase,
				getFilteredLoansUseCase,
			) as T
		}
		throw IllegalArgumentException("It can provide only login viewModel")
	}
}