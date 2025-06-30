package ru.shift.android_intensive_sample.di.details

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import ru.shift.android_intensive_sample.di.network.NetworkModule.retrofit
import ru.shift.android_intensive_sample.feature.details.data.LoanApi
import ru.shift.android_intensive_sample.feature.details.data.LoanConverter
import ru.shift.android_intensive_sample.feature.details.data.LoanRepositoryImpl
import ru.shift.android_intensive_sample.feature.details.domain.GetLoanUseCase
import ru.shift.android_intensive_sample.feature.details.domain.LoanRepository
import ru.shift.android_intensive_sample.feature.details.presentation.LoanDetailsViewModel
import kotlin.jvm.java

object LoanDetailsProvider {

	private val loanApi: LoanApi = retrofit.create(LoanApi::class.java)
	private val loanConverter = LoanConverter()
	private val loanRepository: LoanRepository = LoanRepositoryImpl(loanApi, loanConverter)
	val getLoanUseCase = GetLoanUseCase(loanRepository)
}

@Suppress("UNCHECKED_CAST")
class LoanDetailsViewModelFactory(
	private val getLoanUseCase: GetLoanUseCase,
	private val loanId: Long,
) : ViewModelProvider.Factory {

	override fun <T : ViewModel> create(modelClass: Class<T>): T {
		if (modelClass.isAssignableFrom(LoanDetailsViewModel::class.java)) {
			return LoanDetailsViewModel(getLoanUseCase, loanId) as T
		}
		throw IllegalArgumentException("It can provide only login viewModel")
	}
}