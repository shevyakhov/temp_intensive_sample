package ru.shift.android_intensive_sample.details.domain

interface LoanRepository {

	suspend fun get(id: Long): Loan
}