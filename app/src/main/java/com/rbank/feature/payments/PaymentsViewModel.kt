package com.rbank.feature.payments

import com.rbank.core.base.BaseViewModel
import com.rbank.core.crash.CrashReporter
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class PaymentsViewModel @Inject constructor(
    crashReporter: CrashReporter,
) : BaseViewModel<PaymentsState, PaymentsIntent, PaymentsEffect>(crashReporter) {

    override fun createInitialState(): PaymentsState = PaymentsState

    override suspend fun handleIntent(intent: PaymentsIntent) = Unit
}
