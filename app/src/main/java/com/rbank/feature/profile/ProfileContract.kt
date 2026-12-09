package com.rbank.feature.profile

import com.rbank.core.base.UiEffect
import com.rbank.core.base.UiIntent
import com.rbank.core.base.UiState

data object ProfileState : UiState

sealed interface ProfileIntent : UiIntent

sealed interface ProfileEffect : UiEffect
