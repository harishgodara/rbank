package com.rbank.feature.login

import com.rbank.core.base.BaseViewModel
import com.rbank.core.crash.CrashReporter
import com.rbank.feature.login.data.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val authRepository: AuthRepository,
    crashReporter: CrashReporter,
) : BaseViewModel<LoginState, LoginIntent, LoginEffect>(crashReporter) {

    override fun createInitialState(): LoginState = LoginState()

    override suspend fun handleIntent(intent: LoginIntent) {
        when (intent) {
            is LoginIntent.UsernameChanged -> setState {
                copy(username = intent.value, showUsernameError = false, showInvalidCredentials = false)
            }
            is LoginIntent.PasswordChanged -> setState {
                copy(password = intent.value, showPasswordError = false, showInvalidCredentials = false)
            }
            LoginIntent.TogglePasswordVisibility -> setState {
                copy(isPasswordVisible = !isPasswordVisible)
            }
            LoginIntent.Submit -> submit()
        }
    }

    private fun submit() {
        val username = currentState.username.trim()
        val password = currentState.password.trim()
        if (username.isEmpty() || password.isEmpty()) {
            setState {
                copy(showUsernameError = username.isEmpty(), showPasswordError = password.isEmpty())
            }
            return
        }
        if (authRepository.login(username, password)) {
            setState { copy(password = "", isPasswordVisible = false) }
            sendEffect { LoginEffect.LoggedIn(username) }
        } else {
            setState { copy(username = "", showInvalidCredentials = true) }
            setState { copy(password = "", showInvalidCredentials = true) }
        }
    }
}
