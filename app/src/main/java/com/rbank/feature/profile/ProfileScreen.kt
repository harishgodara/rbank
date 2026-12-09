package com.rbank.feature.profile

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.rbank.R
import com.rbank.core.ui.ScreenContent
import com.rbank.ui.theme.RBankTheme

@Composable
fun ProfileRoute(modifier: Modifier = Modifier, viewModel: ProfileViewModel = viewModel()) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    ProfileScreen(state = state, onIntent = viewModel::onIntent, modifier = modifier)
}

@Composable
fun ProfileScreen(state: ProfileState, onIntent: (ProfileIntent) -> Unit, modifier: Modifier = Modifier) {
    ScreenContent(title = stringResource(R.string.nav_profile), modifier = modifier)
}

@Preview(showBackground = true)
@Composable
private fun ProfileScreenPreview() {
    RBankTheme {
        ProfileScreen(state = ProfileState, onIntent = {})
    }
}
