package com.rbank.feature.home.data

import kotlinx.coroutines.flow.StateFlow

interface HomeRepository {
    val dashboard: StateFlow<Dashboard?>
    suspend fun getDashboard(): Result<Dashboard>
    fun clear()
}
