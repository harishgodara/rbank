package com.rbank.feature.profile

import androidx.lifecycle.viewModelScope
import com.rbank.core.base.BaseViewModel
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
) : BaseViewModel<ProfileState, ProfileIntent, ProfileEffect>() {

    init {
        setState { copy(savedUsername = authRepository.savedUsername()) }
        viewModelScope.launch {
            homeRepository.dashboard.filterNotNull().collect { dashboard ->
                setState { copy(customer = dashboard.customer) }
            }
        }
    }

    override fun createInitialState(): ProfileState = ProfileState()

    override suspend fun handleIntent(intent: ProfileIntent) {
        when (intent) {
            ProfileIntent.Logout -> {
                authRepository.logout()
                homeRepository.clear()
                sendEffect { ProfileEffect.LoggedOut }
            }
        }
    }
}
