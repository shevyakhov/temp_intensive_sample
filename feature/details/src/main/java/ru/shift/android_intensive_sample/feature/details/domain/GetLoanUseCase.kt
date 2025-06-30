package ru.shift.android_intensive_sample.feature.details.domain

class GetLoanUseCase(private val repository: LoanRepository) {

	suspend operator fun invoke(id: Long): Loan =
		repository.get(id)
}