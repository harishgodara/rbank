package com.rbank.feature.home

import com.rbank.core.base.BaseViewModel

class HomeViewModel : BaseViewModel<HomeState, HomeIntent, HomeEffect>() {

    override fun createInitialState(): HomeState = HomeState

    override suspend fun handleIntent(intent: HomeIntent) = Unit
}
