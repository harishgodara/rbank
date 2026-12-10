package com.rbank.feature.home

import com.rbank.core.base.BaseViewModel
import com.rbank.feature.home.data.HomeRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val homeRepository: HomeRepository,
) : BaseViewModel<HomeState, HomeIntent, HomeEffect>() {

    init {
        onIntent(HomeIntent.LoadAccount)
    }

    override fun createInitialState(): HomeState = HomeState()

    override suspend fun handleIntent(intent: HomeIntent) {
        when (intent) {
            HomeIntent.LoadAccount -> loadAccount()
        }
    }

    private suspend fun loadAccount() {
        setState { copy(isLoading = true, error = null) }
        homeRepository.getAccount()
            .onSuccess { account -> setState { copy(isLoading = false, account = account) } }
            .onFailure { e -> setState { copy(isLoading = false, error = e.message) } }
    }
}
