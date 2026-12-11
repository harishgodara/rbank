package com.rbank.feature.cards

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
fun CardsRoute(modifier: Modifier = Modifier, viewModel: CardsViewModel = hiltViewModel()) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    CardsScreen(state = state, onIntent = viewModel::onIntent, modifier = modifier)
}

@Composable
fun CardsScreen(state: CardsState, onIntent: (CardsIntent) -> Unit, modifier: Modifier = Modifier) {
    ScreenContent(title = stringResource(R.string.nav_cards), modifier = modifier)
}

@Preview(showBackground = true)
@Composable
private fun CardsScreenPreview() {
    RBankTheme {
        CardsScreen(state = CardsState, onIntent = {})
    }
}
