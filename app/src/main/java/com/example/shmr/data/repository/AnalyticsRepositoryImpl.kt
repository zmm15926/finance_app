package com.example.shmr.data.repository

import com.example.shmr.domain.models.Transaction
import com.example.shmr.domain.models.MockData
import java.util.Date
import javax.inject.Inject

class AnalyticsRepositoryImpl @Inject constructor() : AnalyticsRepository {

    override suspend fun getTransactions(startDate: Date, endDate: Date): List<Transaction> {
        // ВРЕМЕННО: используем MockData
        // В будущем: заменить на реальный API
        val allTransactions = MockData.getTransactions()
        return allTransactions.filter { it.date in startDate..endDate }
    }
}