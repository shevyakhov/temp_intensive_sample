package ru.shift.android_intensive_sample.history.domain.usecase

import ru.shift.android_intensive_sample.history.domain.entity.LoanHistoryItem
import ru.shift.android_intensive_sample.history.domain.repository.LoanHistoryRepository

class GetLoanHistoryUseCase(private val loanHistoryRepository: LoanHistoryRepository) {

	suspend operator fun invoke(): List<LoanHistoryItem> =
		loanHistoryRepository.get()
}