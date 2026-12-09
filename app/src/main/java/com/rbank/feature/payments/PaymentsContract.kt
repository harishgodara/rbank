package com.rbank.feature.payments

import com.rbank.core.base.UiEffect
import com.rbank.core.base.UiIntent
import com.rbank.core.base.UiState

data object PaymentsState : UiState

sealed interface PaymentsIntent : UiIntent

sealed interface PaymentsEffect : UiEffect
