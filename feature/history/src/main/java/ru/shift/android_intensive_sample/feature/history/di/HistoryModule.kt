package ru.shift.android_intensive_sample.feature.history.di

import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module
import retrofit2.Retrofit
import ru.shift.android_intensive_sample.history.data.LoanHistoryApi
import ru.shift.android_intensive_sample.history.data.converter.LoanHistoryItemConverter
import ru.shift.android_intensive_sample.history.data.repository.LoanHistoryRepositoryImpl
import ru.shift.android_intensive_sample.history.domain.repository.LoanHistoryRepository
import ru.shift.android_intensive_sample.history.domain.usecase.GetFilteredLoansUseCase
import ru.shift.android_intensive_sample.history.domain.usecase.GetLoanHistoryUseCase
import ru.shift.android_intensive_sample.history.presentation.LoanHistoryViewModel

val historyModule = module {
	single { get<Retrofit>().create(LoanHistoryApi::class.java) }
	factoryOf(::LoanHistoryItemConverter)
	factoryOf(::LoanHistoryRepositoryImpl) bind LoanHistoryRepository::class

	factoryOf(::GetLoanHistoryUseCase)
	factoryOf(::GetFilteredLoansUseCase)

	viewModelOf(::LoanHistoryViewModel)
}