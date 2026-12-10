package com.rbank.feature.login

import com.rbank.core.base.UiEffect
import com.rbank.core.base.UiIntent
import com.rbank.core.base.UiState

data class LoginState(
    val username: String = "",
    val password: String = "",
    val isPasswordVisible: Boolean = false,
    val showUsernameError: Boolean = false,
    val showPasswordError: Boolean = false,
    val showInvalidCredentials: Boolean = false,
) : UiState {
    val canSubmit: Boolean get() = username.isNotBlank() && password.isNotBlank()
}

sealed interface LoginIntent : UiIntent {
    data class UsernameChanged(val value: String) : LoginIntent
    data class PasswordChanged(val value: String) : LoginIntent
    data object TogglePasswordVisibility : LoginIntent
    data object Submit : LoginIntent
}

sealed interface LoginEffect : UiEffect {
    data class LoggedIn(val username: String) : LoginEffect
}
