package com.rbank.feature.home.data

import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.CancellationException

@Singleton
class HomeRepository @Inject constructor(
    private val homeApi: HomeApi,
) {

    suspend fun getAccount(): Result<Account> = try {
        Result.success(homeApi.getAccount())
    } catch (e: CancellationException) {
        throw e
    } catch (e: Exception) {
        Result.failure(e)
    }
}
