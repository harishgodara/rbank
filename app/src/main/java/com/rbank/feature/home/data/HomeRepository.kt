package com.rbank.feature.home.data

import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

@Singleton
class HomeRepository @Inject constructor(
    private val homeApi: HomeApi,
) {

    private val _dashboard = MutableStateFlow<Dashboard?>(null)
    val dashboard: StateFlow<Dashboard?> = _dashboard.asStateFlow()

    suspend fun getDashboard(): Result<Dashboard> = try {
        Result.success(homeApi.getDashboard().also { _dashboard.value = it })
    } catch (e: CancellationException) {
        throw e
    } catch (e: Exception) {
        Result.failure(e)
    }

    fun clear() {
        _dashboard.value = null
    }
}
