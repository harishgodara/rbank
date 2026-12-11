package com.rbank.testing

import com.rbank.feature.home.data.Dashboard
import com.rbank.feature.home.data.HomeRepository
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class FakeHomeRepository(
    var result: Result<Dashboard> = Result.success(sampleDashboard),
) : HomeRepository {

    private val _dashboard = MutableStateFlow<Dashboard?>(null)
    override val dashboard: StateFlow<Dashboard?> = _dashboard

    var gate: CompletableDeferred<Unit>? = null
    var getDashboardCalls = 0
        private set

    override suspend fun getDashboard(): Result<Dashboard> {
        getDashboardCalls++
        gate?.await()
        return result.onSuccess { _dashboard.value = it }
    }

    override fun clear() {
        _dashboard.value = null
    }
}
