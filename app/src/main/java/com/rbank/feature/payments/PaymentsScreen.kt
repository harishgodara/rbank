package com.rbank.feature.payments

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.rbank.R
import com.rbank.core.ui.ScreenContent
import com.rbank.ui.theme.RBankTheme

@Composable
fun PaymentsRoute(modifier: Modifier = Modifier, viewModel: PaymentsViewModel = hiltViewModel()) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    PaymentsScreen(state = state, onIntent = viewModel::onIntent, modifier = modifier)
}

@Composable
fun PaymentsScreen(state: PaymentsState, onIntent: (PaymentsIntent) -> Unit, modifier: Modifier = Modifier) {
    ScreenContent(title = stringResource(R.string.nav_payments), modifier = modifier)
}

@Preview(showBackground = true)
@Composable
private fun PaymentsScreenPreview() {
    RBankTheme {
        PaymentsScreen(state = PaymentsState, onIntent = {})
    }
}
