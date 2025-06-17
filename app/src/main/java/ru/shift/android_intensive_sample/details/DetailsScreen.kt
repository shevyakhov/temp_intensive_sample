package ru.shift.android_intensive_sample.details

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import ru.shift.andorid_intensive_sample.R
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import ru.shift.android_intensive_sample.network.NetworkModule

@Composable
fun DetailsScreen(loanId: Long, onBackClick: () -> Unit) {
	var state: DetailsScreenState by remember { mutableStateOf(DetailsScreenState.Loading) }

	LaunchedEffect(Unit) {
		val loanModel = NetworkModule.loanApi.getById(loanId)
		val loan = NetworkModule.loanConverter.convert(loanModel)
		state = DetailsScreenState.Content(loan = loan)
	}

	Column(modifier = Modifier.fillMaxSize()) {

		Row(
			verticalAlignment = Alignment.CenterVertically,
		) {
			IconButton(onClick = onBackClick) {
				Icon(
					modifier = Modifier.padding(start = 8.dp),
					imageVector = Icons.AutoMirrored.Default.ArrowBack,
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
			DetailsScreenState.Loading    -> FullScreenProgressIndicator()
			is DetailsScreenState.Content -> DetailsContent(currentState.loan)
		}
	}
}

@Composable
private fun FullScreenProgressIndicator() {
	Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
		CircularProgressIndicator()
	}
}