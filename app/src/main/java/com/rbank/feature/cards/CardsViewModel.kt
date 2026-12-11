package com.rbank.feature.cards

import com.rbank.core.base.BaseViewModel
import com.rbank.core.crash.CrashReporter
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class CardsViewModel @Inject constructor(
    crashReporter: CrashReporter,
) : BaseViewModel<CardsState, CardsIntent, CardsEffect>(crashReporter) {

    override fun createInitialState(): CardsState = CardsState

    override suspend fun handleIntent(intent: CardsIntent) = Unit
}
