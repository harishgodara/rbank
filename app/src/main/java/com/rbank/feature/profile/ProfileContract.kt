package com.rbank.feature.profile

import com.rbank.core.base.UiEffect
import com.rbank.core.base.UiIntent
import com.rbank.core.base.UiState
import com.rbank.core.locale.AppLanguage
import com.rbank.feature.home.data.Customer

data class ProfileState(
    val customer: Customer? = null,
    val savedUsername: String? = null,
    val language: AppLanguage = AppLanguage.SYSTEM,
) : UiState

sealed interface ProfileIntent : UiIntent {
    data class SelectLanguage(val language: AppLanguage) : ProfileIntent
    data object Logout : ProfileIntent
}

sealed interface ProfileEffect : UiEffect {
    data object LoggedOut : ProfileEffect
}
