package com.rbank.feature.profile

import androidx.lifecycle.viewModelScope
import com.rbank.core.base.BaseViewModel
import com.rbank.core.crash.CrashReporter
import com.rbank.core.locale.LanguageRepository
import com.rbank.feature.home.data.HomeRepository
import com.rbank.feature.login.data.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.launch

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val homeRepository: HomeRepository,
    private val authRepository: AuthRepository,
    private val languageRepository: LanguageRepository,
    crashReporter: CrashReporter,
) : BaseViewModel<ProfileState, ProfileIntent, ProfileEffect>(crashReporter) {

    init {
        setState {
            copy(savedUsername = authRepository.savedUsername(), language = languageRepository.currentLanguage())
        }
        viewModelScope.launch {
            homeRepository.dashboard.filterNotNull().collect { dashboard ->
                setState { copy(customer = dashboard.customer) }
            }
        }
    }

    override fun createInitialState(): ProfileState = ProfileState()

    override suspend fun handleIntent(intent: ProfileIntent) {
        when (intent) {
            is ProfileIntent.SelectLanguage -> if (intent.language != currentState.language) {
                setState { copy(language = intent.language) }
                languageRepository.setLanguage(intent.language)
            }
            ProfileIntent.Logout -> {
                authRepository.logout()
                homeRepository.clear()
                sendEffect { ProfileEffect.LoggedOut }
            }
        }
    }
}
