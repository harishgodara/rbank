package com.rbank.feature.cards

import com.rbank.core.base.UiEffect
import com.rbank.core.base.UiIntent
import com.rbank.core.base.UiState

data object CardsState : UiState

sealed interface CardsIntent : UiIntent

sealed interface CardsEffect : UiEffect
