package ru.shift.android_intensive_sample.feature.details.domain

interface LoanRepository {

	suspend fun get(id: Long): Loan
}