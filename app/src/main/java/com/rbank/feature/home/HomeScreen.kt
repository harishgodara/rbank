package com.rbank.feature.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.rbank.R
import com.rbank.feature.home.data.Account
import com.rbank.feature.home.data.AccountSummary
import com.rbank.feature.home.data.Transaction
import com.rbank.ui.theme.RBankTheme
import java.text.NumberFormat
import java.util.Currency

@Composable
fun HomeRoute(modifier: Modifier = Modifier, viewModel: HomeViewModel = hiltViewModel()) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    HomeScreen(state = state, onIntent = viewModel::onIntent, modifier = modifier)
}

@Composable
fun HomeScreen(state: HomeState, onIntent: (HomeIntent) -> Unit, modifier: Modifier = Modifier) {
    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        when {
            state.isLoading -> CircularProgressIndicator()
            state.account != null -> AccountContent(account = state.account)
            state.error != null -> ErrorContent(onRetry = { onIntent(HomeIntent.LoadAccount) })
        }
    }
}

@Composable
private fun AccountContent(account: Account) {
    val formatter = NumberFormat.getCurrencyInstance().apply {
        currency = Currency.getInstance(account.currency)
    }
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item { BalanceCard(account = account, format = formatter::format) }
        item {
            Text(
                text = stringResource(R.string.home_recent_transactions),
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(top = 8.dp),
            )
        }
        items(account.recentTransactions, key = { it.id }) { transaction ->
            TransactionRow(transaction = transaction, format = formatter::format)
        }
    }
}

@Composable
private fun BalanceCard(account: Account, format: (Double) -> String) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            Text(text = account.accountHolder, style = MaterialTheme.typography.titleMedium)
            Text(
                text = "${account.accountType} · ${account.accountId}",
                style = MaterialTheme.typography.bodySmall,
            )
            Text(
                text = stringResource(R.string.home_available_balance),
                style = MaterialTheme.typography.labelMedium,
                modifier = Modifier.padding(top = 12.dp),
            )
            Text(
                text = format(account.availableBalance),
                style = MaterialTheme.typography.headlineMedium,
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                SummaryItem(stringResource(R.string.home_credits), format(account.summary.totalCredits))
                SummaryItem(stringResource(R.string.home_debits), format(account.summary.totalDebits))
            }
        }
    }
}

@Composable
private fun SummaryItem(label: String, value: String) {
    Column {
        Text(text = label, style = MaterialTheme.typography.labelSmall)
        Text(text = value, style = MaterialTheme.typography.bodyMedium)
    }
}

@Composable
private fun TransactionRow(transaction: Transaction, format: (Double) -> String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(text = transaction.description, style = MaterialTheme.typography.bodyLarge)
            Text(text = transaction.date, style = MaterialTheme.typography.bodySmall)
        }
        val sign = if (transaction.isCredit) "+" else "-"
        Text(
            text = "$sign${format(transaction.amount)}",
            style = MaterialTheme.typography.bodyLarge,
            color = if (transaction.isCredit) Color(0xFF2E7D32) else MaterialTheme.colorScheme.error,
        )
    }
}

@Composable
private fun ErrorContent(onRetry: () -> Unit) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text(text = stringResource(R.string.home_error))
        Button(onClick = onRetry) {
            Text(text = stringResource(R.string.retry))
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun HomeScreenPreview() {
    RBankTheme {
        HomeScreen(
            state = HomeState(
                account = Account(
                    accountId = "ACC-908172",
                    accountHolder = "Ananya Sharma",
                    bankName = "R Bank",
                    accountType = "SAVINGS",
                    currency = "INR",
                    currentBalance = 148250.75,
                    availableBalance = 148250.75,
                    summary = AccountSummary(112000.0, 94500.75, 58250.0, 148250.75),
                    recentTransactions = listOf(
                        Transaction("TXN-1001", "2026-11-28", "Salary Credit", "CREDIT", 85000.0, 148250.75),
                        Transaction("TXN-1002", "2026-11-25", "UPI - Grocery Store", "DEBIT", 1450.0, 63250.75),
                    ),
                ),
            ),
            onIntent = {},
        )
    }
}
