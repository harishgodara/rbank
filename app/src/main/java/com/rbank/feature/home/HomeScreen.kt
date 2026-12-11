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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CloudOff
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.rbank.R
import com.rbank.core.utils.maskBalance
import com.rbank.core.utils.maskEmail
import com.rbank.feature.home.data.BankAccount
import com.rbank.feature.home.data.Customer
import com.rbank.feature.home.data.Dashboard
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
            state.isLoading -> LoadingContent()
            state.errorMessage != null -> ErrorContent(
                message = stringResource(state.errorMessage),
                onRetry = { onIntent(HomeIntent.LoadDashboard) },
            )
            state.dashboard != null -> DashboardContent(
                dashboard = state.dashboard,
                isBalanceVisible = state.isBalanceVisible,
                onToggleBalance = { onIntent(HomeIntent.ToggleBalanceVisibility) },
            )
        }
    }
}

@Composable
private fun DashboardContent(
    dashboard: Dashboard,
    isBalanceVisible: Boolean,
    onToggleBalance: () -> Unit,
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item { WelcomeHeader(customer = dashboard.customer) }
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = stringResource(R.string.home_your_accounts),
                    style = MaterialTheme.typography.titleMedium,
                )
                IconButton(onClick = onToggleBalance) {
                    Icon(
                        imageVector = if (isBalanceVisible) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                        contentDescription = stringResource(
                            if (isBalanceVisible) R.string.home_hide_balances else R.string.home_show_balances,
                        ),
                    )
                }
            }
        }
        items(dashboard.accounts, key = { it.id }) { account ->
            AccountCard(account = account, isBalanceVisible = isBalanceVisible)
        }
    }
}

@Composable
private fun WelcomeHeader(customer: Customer) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            Text(
                text = stringResource(R.string.home_welcome, customer.name),
                style = MaterialTheme.typography.headlineSmall,
            )
            Text(
                text = stringResource(R.string.home_username, customer.username),
                style = MaterialTheme.typography.bodyMedium,
            )
            Text(text = maskEmail(customer.email), style = MaterialTheme.typography.bodyMedium)
        }
    }
}

@Composable
private fun AccountCard(account: BankAccount, isBalanceVisible: Boolean) {
    val locale = LocalConfiguration.current.locales[0]
    val balance = remember(account.balance, account.currency, isBalanceVisible, locale) {
        if (isBalanceVisible) {
            NumberFormat.getCurrencyInstance(locale).apply {
                currency = Currency.getInstance(account.currency)
            }.format(account.balance)
        } else {
            maskBalance(account.currency, locale)
        }
    }
    val hiddenDescription = stringResource(R.string.home_balance_hidden)
    Card(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(text = accountTypeLabel(account.type), style = MaterialTheme.typography.titleSmall)
                Text(text = account.maskedNumber, style = MaterialTheme.typography.bodyMedium)
            }
            Text(
                text = balance,
                style = MaterialTheme.typography.titleMedium,
                modifier = if (isBalanceVisible) {
                    Modifier
                } else {
                    Modifier.semantics { contentDescription = hiddenDescription }
                },
            )
        }
    }
}

@Composable
private fun accountTypeLabel(type: String): String = when (type) {
    "SAVINGS" -> stringResource(R.string.account_type_savings)
    "CURRENT" -> stringResource(R.string.account_type_current)
    "FIXED_DEPOSIT" -> stringResource(R.string.account_type_fixed_deposit)
    else -> type.replace('_', ' ').lowercase().replaceFirstChar { it.uppercase() }
}

@Composable
private fun LoadingContent() {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        CircularProgressIndicator()
        Text(text = stringResource(R.string.home_loading), style = MaterialTheme.typography.bodyMedium)
    }
}

@Composable
private fun ErrorContent(message: String, onRetry: () -> Unit) {
    Column(
        modifier = Modifier.padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Icon(
            imageVector = Icons.Default.CloudOff,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.error,
        )
        Text(text = message, textAlign = TextAlign.Center)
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
                dashboard = Dashboard(
                    customer = Customer("Ananya Sharma", "testuser", "ananya.sharma@example.com"),
                    accounts = listOf(
                        BankAccount("ACC-1001", "SAVINGS", "50100234569081", 148250.75, "INR"),
                        BankAccount("ACC-1002", "CURRENT", "50200987654321", 52300.0, "INR"),
                    ),
                ),
            ),
            onIntent = {},
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun HomeScreenErrorPreview() {
    RBankTheme {
        HomeScreen(state = HomeState(errorMessage = R.string.error_no_internet), onIntent = {})
    }
}
