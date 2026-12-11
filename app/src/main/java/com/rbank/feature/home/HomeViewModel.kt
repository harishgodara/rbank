package com.rbank.feature.home

import com.rbank.core.base.BaseViewModel
import com.rbank.core.crash.CrashReporter
import com.rbank.core.network.toErrorMessage
import com.rbank.feature.home.data.HomeRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val homeRepository: HomeRepository,
    crashReporter: CrashReporter,
) : BaseViewModel<HomeState, HomeIntent, HomeEffect>(crashReporter) {

    init {
        val cached = homeRepository.dashboard.value
        if (cached != null) {
            setState { copy(dashboard = cached) }
        } else {
            onIntent(HomeIntent.LoadDashboard)
        }
    }

    override fun createInitialState(): HomeState = HomeState()

    override suspend fun handleIntent(intent: HomeIntent) {
        when (intent) {
            HomeIntent.LoadDashboard -> loadDashboard()
            HomeIntent.ToggleBalanceVisibility -> setState { copy(isBalanceVisible = !isBalanceVisible) }
        }
    }

    private suspend fun loadDashboard() {
        setState { copy(isLoading = true, errorMessage = null) }
        homeRepository.getDashboard()
            .onSuccess { dashboard -> setState { copy(isLoading = false, dashboard = dashboard) } }
            .onFailure { e -> setState { copy(isLoading = false, errorMessage = e.toErrorMessage()) } }
    }
}
