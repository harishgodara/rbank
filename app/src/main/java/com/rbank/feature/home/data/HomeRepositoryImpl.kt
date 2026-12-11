package com.rbank.feature.home.data

import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

@Singleton
class HomeRepositoryImpl @Inject constructor(
    private val homeApi: HomeApi,
) : HomeRepository {

    private val _dashboard = MutableStateFlow<Dashboard?>(null)
    override val dashboard: StateFlow<Dashboard?> = _dashboard.asStateFlow()

    override suspend fun getDashboard(): Result<Dashboard> = try {
        Result.success(homeApi.getDashboard().also { _dashboard.value = it })
    } catch (e: CancellationException) {
        throw e
    } catch (e: Exception) {
        Result.failure(e)
    }

    override fun clear() {
        _dashboard.value = null
    }
}
