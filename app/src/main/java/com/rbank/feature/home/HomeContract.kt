package com.rbank.feature.home

import com.rbank.core.base.UiEffect
import com.rbank.core.base.UiIntent
import com.rbank.core.base.UiState

data object HomeState : UiState

sealed interface HomeIntent : UiIntent

sealed interface HomeEffect : UiEffect
