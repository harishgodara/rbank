package com.rbank.feature.home

import androidx.annotation.StringRes
import com.rbank.core.base.UiEffect
import com.rbank.core.base.UiIntent
import com.rbank.core.base.UiState
import com.rbank.feature.home.data.Dashboard

data class HomeState(
    val isLoading: Boolean = false,
    val dashboard: Dashboard? = null,
    @StringRes val errorMessage: Int? = null,
    val isBalanceVisible: Boolean = false,
) : UiState

sealed interface HomeIntent : UiIntent {
    data object LoadDashboard : HomeIntent
    data object ToggleBalanceVisibility : HomeIntent
}

sealed interface HomeEffect : UiEffect
