package ru.shift.android_intensive_sample.feature.details.di

import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.bind
import org.koin.dsl.module
import retrofit2.Retrofit
import ru.shift.android_intensive_sample.feature.details.data.LoanApi
import ru.shift.android_intensive_sample.feature.details.data.LoanConverter
import ru.shift.android_intensive_sample.feature.details.data.LoanRepositoryImpl
import ru.shift.android_intensive_sample.feature.details.domain.GetLoanUseCase
import ru.shift.android_intensive_sample.feature.details.domain.LoanRepository
import ru.shift.android_intensive_sample.feature.details.presentation.LoanDetailsViewModel

val detailsModule = module {
	single { get<Retrofit>().create(LoanApi::class.java) }
	factoryOf(::LoanConverter)
	factoryOf(::LoanRepositoryImpl) bind LoanRepository::class

	factoryOf(::GetLoanUseCase)

	viewModel { (loanId: Long) ->
		LoanDetailsViewModel(
			getLoanUseCase = get(),
			router = get(),
			loanId = loanId,
		)
	}
}