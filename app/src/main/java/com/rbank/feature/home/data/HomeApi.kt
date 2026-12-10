package com.rbank.feature.home.data

import com.rbank.core.network.ApiEndpoints
import retrofit2.http.GET

interface HomeApi {

    @GET(ApiEndpoints.DASHBOARD)
    suspend fun getDashboard(): Dashboard
}
