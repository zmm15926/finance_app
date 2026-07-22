package com.example.shmr.data.network

import retrofit2.http.GET
import retrofit2.http.Query


interface ApiService {

    @GET("transactions")
    suspend fun getTransactions(
        @Query("startDate") start: String,   // начало периода, например "2026-07-01"
        @Query("endDate") end: String,       // конец периода, например "2026-07-17"
        @Query("type") type: String? = null  // null = все транзакции, "expense" или "income"
    ): List<TransactionNetwork>  // возвращаем список сетевых моделей
}