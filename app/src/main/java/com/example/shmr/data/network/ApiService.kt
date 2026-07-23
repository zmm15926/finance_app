package com.example.shmr.data.network

import retrofit2.http.GET
import retrofit2.http.Query


interface ApiService {

    @GET("transactions")
    suspend fun getTransactions(
        @Query("startDate") start: String,
        @Query("endDate") end: String,
        @Query("type") type: String? = null
    ): List<TransactionNetwork>
}