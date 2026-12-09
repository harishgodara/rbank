package com.rbank.feature.payments

import com.rbank.core.base.BaseViewModel

class PaymentsViewModel : BaseViewModel<PaymentsState, PaymentsIntent, PaymentsEffect>() {

    override fun createInitialState(): PaymentsState = PaymentsState

    override suspend fun handleIntent(intent: PaymentsIntent) = Unit
}
