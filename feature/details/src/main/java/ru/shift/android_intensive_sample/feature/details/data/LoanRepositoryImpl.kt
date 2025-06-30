package ru.shift.android_intensive_sample.feature.details.data

import ru.shift.android_intensive_sample.feature.details.domain.Loan
import ru.shift.android_intensive_sample.feature.details.domain.LoanRepository

class LoanRepositoryImpl(
	private val dataSource: LoanApi,
	private val converter: LoanConverter,
) : LoanRepository {

	override suspend fun get(id: Long): Loan =
		dataSource.getById(id)
			.let(converter::convert)
}