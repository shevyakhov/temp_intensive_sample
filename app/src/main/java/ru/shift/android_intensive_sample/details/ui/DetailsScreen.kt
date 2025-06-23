package ru.shift.android_intensive_sample.details.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch
import ru.shift.andorid_intensive_sample.R
import ru.shift.android_intensive_sample.details.domain.Loan
import ru.shift.android_intensive_sample.details.presentation.DetailsScreenState
import ru.shift.android_intensive_sample.main.FullScreenProgressIndicator
import ru.shift.android_intensive_sample.network.NetworkModule

@Composable
fun DetailsScreen(loanId: Long, onBackClick: () -> Unit) {
	var state: DetailsScreenState by remember { mutableStateOf(DetailsScreenState.Loading) }
	val coroutineScope = rememberCoroutineScope()

	LaunchedEffect(Unit) {
		try {
			val loan = getLoanById(loanId)
			state = DetailsScreenState.Content(loan = loan)
		} catch (e: Exception) {
			state = DetailsScreenState.Error(message = e.message.orEmpty())
		}
	}

	Column(
		modifier = Modifier
			.fillMaxSize()
			.background(MaterialTheme.colorScheme.background)
	) {
		Row(
			verticalAlignment = Alignment.CenterVertically,
		) {
			IconButton(onClick = onBackClick) {
				Icon(
					modifier = Modifier.padding(start = 8.dp),
					painter = painterResource(R.drawable.ic_arrow_back),
					contentDescription = "",
				)
			}

			Text(
				modifier = Modifier
					.fillMaxWidth()
					.padding(vertical = 12.dp, horizontal = 8.dp),
				text = stringResource(id = R.string.details_title),
				style = MaterialTheme.typography.titleLarge,
			)
		}

		when (val currentState = state) {
			DetailsScreenState.Loading -> FullScreenProgressIndicator()
			is DetailsScreenState.Content -> DetailsContent(currentState.loan.id)
			is DetailsScreenState.Error -> DetailsError(
				message = currentState.message,
				onRetry = {
					state = DetailsScreenState.Loading
					coroutineScope.launch {
						try {
							val loan = getLoanById(loanId)
							state = DetailsScreenState.Content(loan = loan)
						} catch (e: Exception) {
							state = DetailsScreenState.Error(message = e.message.orEmpty())
						}
					}
				}
			)
		}
	}
}

private suspend fun getLoanById(loanId: Long): Loan {
	val loanModel = NetworkModule.loanApi.getById(loanId)
	return NetworkModule.loanConverter.convert(loanModel)
}