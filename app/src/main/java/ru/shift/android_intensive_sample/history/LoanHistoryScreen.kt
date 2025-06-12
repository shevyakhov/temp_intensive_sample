package ru.shift.android_intensive_sample.history

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import ru.shift.andorid_intensive_sample.R
import ru.shift.android_intensive_sample.data.LoanHistoryItem
import ru.shift.android_intensive_sample.formatAmountText
import ru.shift.android_intensive_sample.formatBorrowerName
import ru.shift.android_intensive_sample.formatLoanStatus


@Composable
fun LoanHistoryScreen(modifier: Modifier) {
    Column(
        modifier = modifier.fillMaxSize()
    ) {
        Title()

        Search()

        LoanHistoryList()
    }
}

@Composable
private fun Title() {
    Text(
        text = stringResource(R.string.history_title),
        style = MaterialTheme.typography.titleLarge,
        modifier = Modifier.padding(horizontal = 16.dp),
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
private fun LoanHistoryList(loanHistoryItems: List<LoanHistoryItem> = emptyList()) {
    LazyColumn {
        items(loanHistoryItems) { item ->
            LoanHistoryListItem(item)
        }
    }
}

@Composable
private fun LoanHistoryListItem(item: LoanHistoryItem) {
    Column(
        Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp, horizontal = 16.dp)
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