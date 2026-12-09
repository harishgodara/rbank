package com.rbank.feature.cards

import com.rbank.core.base.BaseViewModel

class CardsViewModel : BaseViewModel<CardsState, CardsIntent, CardsEffect>() {

    override fun createInitialState(): CardsState = CardsState

    override suspend fun handleIntent(intent: CardsIntent) = Unit
}
