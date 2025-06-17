package ru.shift.android_intensive_sample.history

import android.content.ContentValues.TAG
import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import ru.shift.andorid_intensive_sample.R
import ru.shift.android_intensive_sample.data.LoanHistoryItem
import ru.shift.android_intensive_sample.data.getLoanHistoryItems
import ru.shift.android_intensive_sample.formatAmountText
import ru.shift.android_intensive_sample.formatBorrowerName
import ru.shift.android_intensive_sample.formatLoanStatus
import ru.shift.android_intensive_sample.network.NetworkModule
import ru.shift.android_intensive_sample.ui.theme.AndoridintensivesampleTheme

@Composable
fun LoanHistoryScreen(onItemClick: (loanId: Long) -> Unit, modifier: Modifier = Modifier) {
    var state by remember {
        mutableStateOf(
            LoanHistoryState(
                loans = emptyList(),
                searchState = SearchState.Found(
                    query = "",
                    loans = getLoanHistoryItems()
                )
            )
        )
    }

    // Действие при запуске экрана
    LaunchedEffect(Unit) {
        try {
            val loanHistoryItemModels = NetworkModule.loanHistoryApi.getAll()
            val loanHistoryItems = loanHistoryItemModels.map(NetworkModule.loanHistoryItemConverter::convert)
            state = state.copy(loans = loanHistoryItems)
        } catch (e: Exception) {
            Log.e(TAG, "LoanHistoryScreen: ", e)
        }
    }

    Column(
	    modifier = modifier
			.fillMaxSize()
			.background(MaterialTheme.colorScheme.background)
    ) {
        Title()

        Search(
            text = state.searchState.query,
            onValueChange = { state = findLoans(it, state) }
        )

        when (val searchState = state.searchState) {
            is SearchState.Found -> LoanHistoryList(onItemClick = onItemClick, loanHistoryItems = searchState.loans)
            is SearchState.NotFound -> NotFoundText()
        }
    }
}

@Composable
private fun Title() {
    Text(
        text = stringResource(R.string.history_title),
        style = MaterialTheme.typography.titleLarge,
        modifier = Modifier.padding(top = 16.dp, start = 16.dp, end = 16.dp),
    )
}

@Composable
private fun Search(
    text: String = "",
    onValueChange: (String) -> Unit = {},
) {
    OutlinedTextField(
        value = text,
        onValueChange = onValueChange,
        label = {
            Text(text = stringResource(R.string.history_search))
        },
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp, horizontal = 16.dp),
    )
}

@Composable
private fun LoanHistoryList(onItemClick: (loanId: Long) -> Unit, loanHistoryItems: List<LoanHistoryItem> = emptyList()) {
    LazyColumn(modifier = Modifier.fillMaxHeight()) {
        items(loanHistoryItems) { item ->
            LoanHistoryListItem(item = item, onClick = onItemClick)
        }
    }
}

@Composable
private fun LoanHistoryListItem(item: LoanHistoryItem, onClick: (loanId: Long) -> Unit) {
    Column(
        Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp, horizontal = 16.dp)
            .clickable { onClick(item.id) }
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Text(
                text = formatBorrowerName(firstName = item.firstName, lastName = item.lastName),
                style = MaterialTheme.typography.bodyLarge,
            )
            Text(
                text = formatLoanStatus(status = item.status),
                style = MaterialTheme.typography.bodyLarge,
            )
        }
        Text(
            text = stringResource(
                R.string.history_amount_with_percent_pattern,
                formatAmountText(amount = item.amount),
                item.percent,
            ),
            style = MaterialTheme.typography.bodyMedium,
        )
    }
}

@Composable
private fun NotFoundText() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = stringResource(R.string.history_search_not_found),
            style = MaterialTheme.typography.bodyLarge,
        )
    }
}