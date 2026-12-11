package com.rbank.feature.home.data

import com.rbank.core.crash.CrashReporter
import java.io.IOException
import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import retrofit2.HttpException

@Singleton
class HomeRepositoryImpl @Inject constructor(
    private val homeApi: HomeApi,
    private val crashReporter: CrashReporter,
) : HomeRepository {

    private val _dashboard = MutableStateFlow<Dashboard?>(null)
    override val dashboard: StateFlow<Dashboard?> = _dashboard.asStateFlow()

    override suspend fun getDashboard(): Result<Dashboard> = try {
        Result.success(homeApi.getDashboard().also { _dashboard.value = it })
    } catch (e: CancellationException) {
        throw e
    } catch (e: Exception) {
        if (e !is IOException && e !is HttpException) {
            crashReporter.recordException(e, "Dashboard request failed")
        }
        Result.failure(e)
    }

    override fun clear() {
        _dashboard.value = null
    }
}
