package com.rbank.feature.startup

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rbank.feature.home.data.HomeRepository
import com.rbank.feature.login.data.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlin.time.Duration.Companion.milliseconds
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withTimeoutOrNull

data class StartupState(val isReady: Boolean = false, val isLoggedIn: Boolean = false)

@HiltViewModel
class StartupViewModel @Inject constructor(
    private val authRepository: AuthRepository,
    private val homeRepository: HomeRepository,
) : ViewModel() {

    private val _state = MutableStateFlow(StartupState())
    val state: StateFlow<StartupState> = _state.asStateFlow()

    init {
        viewModelScope.launch {
            val loggedIn = authRepository.isLoggedIn()
            if (loggedIn) {
                withTimeoutOrNull(SPLASH_TIMEOUT) { homeRepository.getDashboard() }
            }
            _state.value = StartupState(isReady = true, isLoggedIn = loggedIn)
        }
    }

    private companion object {
        val SPLASH_TIMEOUT = 2_500.milliseconds
    }
}
