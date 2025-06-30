package ru.shift.android_intensive_sample.shared.loan.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import ru.shift.andorid_intensive_sample.shared.loan.R
import ru.shift.android_intensive_sample.shared.loan.domain.entity.LoanStatus

@Composable
fun formatLoanStatus(status: LoanStatus): String =
	when (status) {
		LoanStatus.APPROVED   -> stringResource(R.string.approved)
		LoanStatus.REGISTERED -> stringResource(R.string.registered)
		LoanStatus.REJECTED   -> stringResource(R.string.rejected)
	}