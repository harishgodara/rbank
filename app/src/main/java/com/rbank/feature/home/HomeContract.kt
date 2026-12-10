package com.rbank.feature.home

import com.rbank.core.base.UiEffect
import com.rbank.core.base.UiIntent
import com.rbank.core.base.UiState
import com.rbank.feature.home.data.Account

data class HomeState(
    val isLoading: Boolean = false,
    val account: Account? = null,
    val error: String? = null,
) : UiState

sealed interface HomeIntent : UiIntent {
    data object LoadAccount : HomeIntent
}

sealed interface HomeEffect : UiEffect
