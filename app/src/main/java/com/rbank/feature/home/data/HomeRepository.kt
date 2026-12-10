package com.rbank.feature.home.data

import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.CancellationException

@Singleton
class HomeRepository @Inject constructor(
    private val homeApi: HomeApi,
) {

    suspend fun getDashboard(): Result<Dashboard> = try {
        Result.success(homeApi.getDashboard())
    } catch (e: CancellationException) {
        throw e
    } catch (e: Exception) {
        Result.failure(e)
    }
}
